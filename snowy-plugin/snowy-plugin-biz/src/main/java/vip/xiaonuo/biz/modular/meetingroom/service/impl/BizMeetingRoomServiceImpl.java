/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.meetingroom.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.meetingorder.entity.BizMeetingOrder;
import vip.xiaonuo.biz.modular.meetingorder.param.BizMeetingOrderListParam;
import vip.xiaonuo.biz.modular.meetingorder.service.BizMeetingOrderService;
import vip.xiaonuo.biz.modular.meetingroom.entity.BizMeetingRoom;
import vip.xiaonuo.biz.modular.meetingroom.mapper.BizMeetingRoomMapper;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomAddParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomEditParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomIdParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomPageParam;
import vip.xiaonuo.biz.modular.meetingroom.service.BizMeetingRoomService;
import vip.xiaonuo.biz.modular.meetingroom.vo.BizMeetingRoomVO;
import vip.xiaonuo.biz.modular.relation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.BizRelationService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 会议室管理Service接口实现类
 *
 * @author wsx
 * @date  2025/02/14 14:32
 **/
@Service
public class BizMeetingRoomServiceImpl extends ServiceImpl<BizMeetingRoomMapper, BizMeetingRoom> implements BizMeetingRoomService {

    @Resource
    private BizMeetingOrderService bizMeetingOrderService;

    @Resource
    private BizUserService bizUserService;

    @Resource
    private BizRelationService bizRelationService;


    @Override
    public Page<BizMeetingRoom> page(BizMeetingRoomPageParam bizMeetingRoomPageParam) {
        QueryWrapper<BizMeetingRoom> queryWrapper = new QueryWrapper<BizMeetingRoom>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizMeetingRoomPageParam.getMtName())) {
            queryWrapper.lambda().like(BizMeetingRoom::getMtName, bizMeetingRoomPageParam.getMtName());
        }
        if(ObjectUtil.isAllNotEmpty(bizMeetingRoomPageParam.getSortField(), bizMeetingRoomPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizMeetingRoomPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizMeetingRoomPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizMeetingRoomPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizMeetingRoom::getId);
        }
        BizMeetingOrderListParam bizMeetingOrderListParam = new BizMeetingOrderListParam();
        bizMeetingOrderListParam.setMeetingOrderStatus(1);
        bizMeetingOrderListParam.setMeetingStartTime(bizMeetingRoomPageParam.getOrderStartTime());
        bizMeetingOrderListParam.setMeetingEndTime(bizMeetingRoomPageParam.getOrderEndTime());
        List<BizMeetingOrder> bizMeetingOrderList = bizMeetingOrderService.list(bizMeetingOrderListParam);
        Page<BizMeetingRoom> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        if (CollUtil.isNotEmpty(bizMeetingOrderList)){
            Map<String, List<BizMeetingOrder>> collect = bizMeetingOrderList.stream().collect(Collectors.groupingBy(BizMeetingOrder::getRoomId));
            for (BizMeetingRoom record : page.getRecords()) {
                if (collect.containsKey(record.getId())){
                    record.setBizMeetingOrderList(collect.get(record.getId()));
                }
            }
        }
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizMeetingRoomAddParam bizMeetingRoomAddParam) {
        BizMeetingRoom bizMeetingRoom = BeanUtil.toBean(bizMeetingRoomAddParam, BizMeetingRoom.class);
        this.save(bizMeetingRoom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizMeetingRoomEditParam bizMeetingRoomEditParam) {
        BizMeetingRoom bizMeetingRoom = this.queryEntity(bizMeetingRoomEditParam.getId());
        BeanUtil.copyProperties(bizMeetingRoomEditParam, bizMeetingRoom);
        this.updateById(bizMeetingRoom);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizMeetingRoomIdParam> bizMeetingRoomIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizMeetingRoomIdParamList, BizMeetingRoomIdParam::getId));
    }

    @Override
    public BizMeetingRoom detail(BizMeetingRoomIdParam bizMeetingRoomIdParam) {
        return this.queryEntity(bizMeetingRoomIdParam.getId());
    }

    @Override
    public BizMeetingRoom queryEntity(String id) {
        BizMeetingRoom bizMeetingRoom = this.getById(id);
        if(ObjectUtil.isEmpty(bizMeetingRoom)) {
            throw new CommonException("会议室管理不存在，id值为：{}", id);
        }
        return bizMeetingRoom;
    }

    @Override
    public List<Map<String,Object>> queryRoomList(BizMeetingRoomPageParam bizMeetingRoomPageParam) {
        List<BizMeetingRoom> roomList= this.list();
        List<Map<String,Object>> result = CollUtil.newArrayList();
        if(CollUtil.isEmpty(roomList)) return null;
        QueryWrapper<BizMeetingOrder> orderQueryWrapper = new QueryWrapper<BizMeetingOrder>().checkSqlInjection();
        orderQueryWrapper.lambda().orderByAsc(BizMeetingOrder::getMeetingStartTime);
        orderQueryWrapper.lambda().between(BizMeetingOrder::getMeetingStartTime,bizMeetingRoomPageParam.getOrderStartTime(),bizMeetingRoomPageParam.getOrderEndTime());
        List<BizMeetingOrder> orderList = bizMeetingOrderService.list(orderQueryWrapper);
        Map<String, List<BizMeetingOrder>> orderMap = orderList.stream().collect(Collectors.groupingBy(BizMeetingOrder::getRoomId));
        List<BizUser> userList = bizUserService.list();

        result = roomList.stream().map(x -> {
            Map<String,Object> map = new HashMap<>();
            map.put("Id",x.getId());
            map.put("mtName",x.getMtName());
            map.put("mtPeoplenum",x.getMtPeoplenum());
            List<BizMeetingOrder> subOrderList = orderMap.get(x.getId());
            for (int i = 1; i <= 7; i++) {
                String day = "week" + i;
                BizMeetingRoomVO.Week week = new BizMeetingRoomVO.Week();
                DateTime offset = DateUtil.offset(bizMeetingRoomPageParam.getOrderStartTime(), DateField.DAY_OF_MONTH, i -1);
                week.setDate(DateUtil.format(offset, "yyyy-MM-dd"));
                week.setCan_reser(true);
                if(DateUtil.compare(offset, DateUtil.date(), DatePattern.NORM_DATE_PATTERN) < 0) week.setCan_reser(false) ;
                if(CollUtil.isNotEmpty(subOrderList)){
                    week.setAm(getOrderList(subOrderList,userList,offset,"AM"));
                    week.setPm(getOrderList(subOrderList,userList,offset,"PM"));
                    week.setAll(getOrderList(subOrderList,userList,offset,"ALL"));
                }
                map.put(day,week);
            }
            return map;
        }).collect(Collectors.toList());
        return result;
    }

    public List<BizMeetingRoomVO.OrderList> getOrderList(List<BizMeetingOrder> orderList,List<BizUser> userList,Date date,String timePeriod){
        List<BizMeetingOrder> collect = orderList.stream().filter(y -> ObjectUtil.equal(DateUtil.format(y.getMeetingStartTime(), "yyyy-MM-dd"), DateUtil.format(date, "yyyy-MM-dd")) && ObjectUtil.equal(y.getTimePeriod(),timePeriod)).collect(Collectors.toList());
        List<BizMeetingRoomVO.OrderList> result = BeanUtil.copyToList(collect, BizMeetingRoomVO.OrderList.class);
        for (BizMeetingRoomVO.OrderList order : result) {
            List<String> participantsList = bizRelationService.getRelationTargetIdListByObjectIdAndCategory(order.getId(), BizRelationCategoryEnum.BIZ_MEETING_ORDER_USER.getValue());
            String name = userList.stream().filter(x -> ObjectUtil.contains(participantsList, x.getId())).map(BizUser::getName).collect(Collectors.joining(","));
            order.setParticipants(name);
        }
        return result;
    }
}
