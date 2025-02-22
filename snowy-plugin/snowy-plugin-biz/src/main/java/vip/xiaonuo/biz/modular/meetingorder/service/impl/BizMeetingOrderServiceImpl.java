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
package vip.xiaonuo.biz.modular.meetingorder.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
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
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.meetingorder.entity.BizMeetingOrder;
import vip.xiaonuo.biz.modular.meetingorder.mapper.BizMeetingOrderMapper;
import vip.xiaonuo.biz.modular.meetingorder.param.*;
import vip.xiaonuo.biz.modular.meetingorder.service.BizMeetingOrderService;
import vip.xiaonuo.biz.modular.meetingorder.vo.BizMeetingRoomOrderVO;
import vip.xiaonuo.biz.modular.meetingroom.entity.BizMeetingRoom;
import vip.xiaonuo.biz.modular.meetingroom.service.BizMeetingRoomService;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;
import vip.xiaonuo.biz.modular.relation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.BizRelationService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.dev.api.DevMessageApi;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 会议预约管理Service接口实现类
 *
 * @author wsx
 * @date  2025/02/14 14:41
 **/
@Service
public class BizMeetingOrderServiceImpl extends ServiceImpl<BizMeetingOrderMapper, BizMeetingOrder> implements BizMeetingOrderService {

    @Resource
    private BizMeetingRoomService bizMeetingRoomService;

    @Resource
    private DevMessageApi devMessageApi;

    @Resource
    private BizRelationService bizRelationService;

    @Resource
    private BizOAFileService bizOAFileService;

    @Resource
    private BizUserService bizUserService;


    @Override
    public Page<BizMeetingOrder> page(BizMeetingOrderPageParam bizMeetingOrderPageParam) {
        QueryWrapper<BizMeetingOrder> queryWrapper = new QueryWrapper<BizMeetingOrder>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizMeetingOrderPageParam.getTimePeriod())) {
            queryWrapper.lambda().eq(BizMeetingOrder::getTimePeriod, bizMeetingOrderPageParam.getTimePeriod());
        }
        if(ObjectUtil.isNotEmpty(bizMeetingOrderPageParam.getMeetingSubject())) {
            queryWrapper.lambda().like(BizMeetingOrder::getMeetingSubject, bizMeetingOrderPageParam.getMeetingSubject());
        }
        if(ObjectUtil.isNotEmpty(bizMeetingOrderPageParam.getStartMeetingTime()) && ObjectUtil.isNotEmpty(bizMeetingOrderPageParam.getEndMeetingTime())) {
            queryWrapper.lambda().between(BizMeetingOrder::getMeetingStartTime, bizMeetingOrderPageParam.getStartMeetingTime(), bizMeetingOrderPageParam.getEndMeetingTime());
        }
        if(ObjectUtil.isAllNotEmpty(bizMeetingOrderPageParam.getSortField(), bizMeetingOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizMeetingOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizMeetingOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizMeetingOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizMeetingOrder::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizMeetingOrderAddParam bizMeetingOrderAddParam) {
        BizMeetingRoom bizMeetingRoom = bizMeetingRoomService.queryEntity(bizMeetingOrderAddParam.getRoomId());
        if (bizMeetingRoom.getMtStatus().equals(0)){
            throw new CommonException("该会议室已停用，请选择其他会议室");
        }
        if (bizMeetingOrderAddParam.getInform().equals(1)){
            if (CollUtil.isEmpty(bizMeetingOrderAddParam.getUserIds())){
                throw new CommonException("请选择参会人员");
            }
        }
        String currentId = StpLoginUserUtil.getLoginUser().getId();
        if (currentId == null) {
            throw new CommonException("无法获取当前登录用户信息");
        }
        //添加当前用户到参会人列表
        bizMeetingOrderAddParam.getUserIds().add(currentId);
        DateTime startTime = DateUtil.parse(bizMeetingOrderAddParam.getStartTime(), "HH:mm:ss");
        DateTime endTime = DateUtil.parse(bizMeetingOrderAddParam.getEndTime(), "HH:mm:ss");
        DateTime startDate = DateUtil.date(bizMeetingOrderAddParam.getMeetingStartTime()).setField(Calendar.HOUR_OF_DAY,startTime.getField(java.util.Calendar.HOUR_OF_DAY))
                .setField(Calendar.MINUTE,startTime.getField(Calendar.MINUTE));
        DateTime endDate = DateUtil.date(bizMeetingOrderAddParam.getMeetingStartTime()).setField(Calendar.HOUR_OF_DAY,endTime.getField(java.util.Calendar.HOUR_OF_DAY))
                .setField(Calendar.MINUTE,endTime.getField(Calendar.MINUTE));
        bizMeetingOrderAddParam.setMeetingStartTime(startDate);
        bizMeetingOrderAddParam.setMeetingEndTime(endDate);

        if (bizMeetingOrderAddParam.getMeetingStartTime().after(bizMeetingOrderAddParam.getMeetingEndTime())){
            throw new CommonException("会议开始时间不能大于结束时间");
        }
        if (bizMeetingOrderAddParam.getMeetingStartTime().before(new Date())){
            throw new CommonException("会议开始时间不能小于当前时间");
        }

        isOrder(bizMeetingOrderAddParam.getRoomId(),bizMeetingOrderAddParam.getMeetingStartTime(),bizMeetingOrderAddParam.getMeetingEndTime());
        BizMeetingOrder bizMeetingOrder = BeanUtil.toBean(bizMeetingOrderAddParam, BizMeetingOrder.class);
        this.save(bizMeetingOrder);
        bizRelationService.saveRelationBatchWithAppend(bizMeetingOrder.getId(),bizMeetingOrderAddParam.getUserIds(), BizRelationCategoryEnum.BIZ_MEETING_ORDER_USER.getValue());
        if (bizMeetingOrderAddParam.getInform().equals(1)){
            devMessageApi.sendMessageWithContent(bizMeetingOrderAddParam.getUserIds(),bizMeetingOrderAddParam.getMeetingSubject(),bizMeetingOrderAddParam.getInformContent());
        }

        if (CollUtil.isNotEmpty(bizMeetingOrderAddParam.getMeetingFiles())){
            bizOAFileService.saveBatch(bizMeetingOrderAddParam.getMeetingFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizMeetingOrderEditParam bizMeetingOrderEditParam) {
        BizMeetingRoom bizMeetingRoom = bizMeetingRoomService.queryEntity(bizMeetingOrderEditParam.getRoomId());
        BizMeetingOrder bizMeetingOrder = this.queryEntity(bizMeetingOrderEditParam.getId());
        if (bizMeetingRoom.getMtStatus().equals(0)){
            throw new CommonException("该会议室已停用，请选择其他会议室");
        }
        if (bizMeetingOrderEditParam.getInform().equals(1)){
            if (CollUtil.isEmpty(bizMeetingOrderEditParam.getUserIds())){
                throw new CommonException("请选择参会人员");
            }
        }
        String currentId = StpLoginUserUtil.getLoginUser().getId();
        if (currentId == null) {
            throw new CommonException("无法获取当前登录用户信息");
        }

        //添加当前用户到参会人列表
        bizMeetingOrderEditParam.getUserIds().add(currentId);
        DateTime startTime = DateUtil.parse(bizMeetingOrderEditParam.getStartTime(), "HH:mm:ss");
        DateTime endTime = DateUtil.parse(bizMeetingOrderEditParam.getEndTime(), "HH:mm:ss");
        DateTime startDate = DateUtil.date(bizMeetingOrderEditParam.getMeetingStartTime()).setField(Calendar.HOUR_OF_DAY,startTime.getField(java.util.Calendar.HOUR_OF_DAY))
                .setField(Calendar.MINUTE,startTime.getField(Calendar.MINUTE));
        DateTime endDate = DateUtil.date(bizMeetingOrderEditParam.getMeetingStartTime()).setField(Calendar.HOUR_OF_DAY,endTime.getField(java.util.Calendar.HOUR_OF_DAY))
                .setField(Calendar.MINUTE,endTime.getField(Calendar.MINUTE));
        bizMeetingOrderEditParam.setMeetingStartTime(startDate);
        bizMeetingOrderEditParam.setMeetingEndTime(endDate);

        if (bizMeetingOrderEditParam.getMeetingStartTime().after(bizMeetingOrderEditParam.getMeetingEndTime())){
            throw new CommonException("会议开始时间不能大于结束时间");
        }
        if (bizMeetingOrderEditParam.getMeetingStartTime().before(new Date())){
            throw new CommonException("会议开始时间不能小于当前时间");
        }
        isOrder(bizMeetingOrderEditParam.getRoomId(),bizMeetingOrderEditParam.getMeetingStartTime(),bizMeetingOrderEditParam.getMeetingEndTime());
        BeanUtil.copyProperties(bizMeetingOrderEditParam, bizMeetingOrder);
        this.updateById(bizMeetingOrder);

        bizRelationService.saveRelationBatchWithClear(bizMeetingOrder.getId(),bizMeetingOrderEditParam.getUserIds(), BizRelationCategoryEnum.BIZ_MEETING_ORDER_USER.getValue());
        if (bizMeetingOrderEditParam.getInform().equals(1)){
            devMessageApi.sendMessageWithContent(bizMeetingOrderEditParam.getUserIds(),bizMeetingOrderEditParam.getMeetingSubject(),bizMeetingOrderEditParam.getInformContent());
        }
        if (CollUtil.isNotEmpty(bizMeetingOrderEditParam.getMeetingFiles())){
            bizOAFileService.saveBatch(bizMeetingOrderEditParam.getMeetingFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizMeetingOrderIdParam> bizMeetingOrderIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizMeetingOrderIdParamList, BizMeetingOrderIdParam::getId));
    }

    @Override
    public BizMeetingOrder detail(BizMeetingOrderIdParam bizMeetingOrderIdParam) {
        return this.queryEntity(bizMeetingOrderIdParam.getId());
    }

    @Override
    public BizMeetingOrder queryEntity(String id) {
        BizMeetingOrder bizMeetingOrder = this.getById(id);
        if(ObjectUtil.isEmpty(bizMeetingOrder)) {
            throw new CommonException("会议预约管理不存在，id值为：{}", id);
        }
        return bizMeetingOrder;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void cancel(BizMeetingOrderIdParam bizMeetingOrderIdParam) {
        BizMeetingOrder bizMeetingOrder = queryEntity(bizMeetingOrderIdParam.getId());
        if (bizMeetingOrder.getMeetingOrderStatus().equals(0)){
            throw new CommonException("该会议已撤销");
        }
        bizMeetingOrder.setMeetingOrderStatus(0);
        this.updateById(bizMeetingOrder);
        List<String> userIds = bizRelationService.getRelationTargetIdListByObjectIdAndCategory(bizMeetingOrderIdParam.getId(), BizRelationCategoryEnum.BIZ_MEETING_ORDER_USER.getValue());
        if (CollUtil.isNotEmpty(userIds)){
            devMessageApi.sendMessageWithContent(userIds,"会议撤销通知",bizMeetingOrder.getMeetingSubject()+"会议撤销通知");
        }

    }

    @Override
    public Page<BizMeetingRoomOrderVO> orderPage(BizMeetingRoomOrderPageParam bizMeetingOrderPageParam) {
        QueryWrapper<BizMeetingOrder> queryWrapper = new QueryWrapper<BizMeetingOrder>();
        return this.baseMapper.orderPage(CommonPageRequest.defaultPage(),queryWrapper);
    }

    @Override
    public List<BizMeetingOrder> list(BizMeetingOrderListParam bizMeetingOrderQueryParam) {
        QueryWrapper<BizMeetingOrder> queryWrapper = new QueryWrapper<>();
        if (ObjectUtil.isNotEmpty(bizMeetingOrderQueryParam.getRoomId())){
            queryWrapper.lambda().eq(BizMeetingOrder::getId, bizMeetingOrderQueryParam.getRoomId());
        }
        if (ObjectUtil.isNotEmpty(bizMeetingOrderQueryParam.getTimePeriod())){
            queryWrapper.lambda().eq(BizMeetingOrder::getTimePeriod, bizMeetingOrderQueryParam.getTimePeriod());
        }
        if (ObjectUtil.isNotEmpty(bizMeetingOrderQueryParam.getMeetingOrderStatus())){
            queryWrapper.lambda().eq(BizMeetingOrder::getMeetingOrderStatus, bizMeetingOrderQueryParam.getMeetingOrderStatus());
        }
        if (ObjectUtil.isNotEmpty(bizMeetingOrderQueryParam.getMeetingStartTime())){
            queryWrapper.lambda().ge(BizMeetingOrder::getMeetingStartTime, bizMeetingOrderQueryParam.getMeetingStartTime());
        }
        if (ObjectUtil.isNotEmpty(bizMeetingOrderQueryParam.getMeetingEndTime())){
            queryWrapper.lambda().le(BizMeetingOrder::getMeetingEndTime, bizMeetingOrderQueryParam.getMeetingEndTime());
        }
        return this.list(queryWrapper);
    }

    @Override
    public Page<BizMeetingRoomOrderVO> getMyMeetingOrderList(BizMeetingOrderPageParam bizMeetingOrderPageParam) {
        Page<BizMeetingRoomOrderVO> result = new Page<>();
        String currentId = StpLoginUserUtil.getLoginUser().getId();
        if (currentId == null) {
            throw new CommonException("无法获取当前登录用户信息");
        }
        List<BizUser> userList = bizUserService.list();
        QueryWrapper<BizMeetingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().between(BizMeetingOrder::getMeetingStartTime, bizMeetingOrderPageParam.getStartMeetingTime(), bizMeetingOrderPageParam.getEndMeetingTime());
        if(ObjectUtil.equal(bizMeetingOrderPageParam.getType(),1)) queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_MEETING_PARTICIPANTS P WHERE P.USER_ID = " + currentId +")"));
        if(ObjectUtil.isAllNotEmpty(bizMeetingOrderPageParam.getSortField(), bizMeetingOrderPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizMeetingOrderPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizMeetingOrderPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizMeetingOrderPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizMeetingOrder::getId);
        }
        Page<BizMeetingOrder> page = this.page(CommonPageRequest.defaultPage(),queryWrapper);
        if(CollUtil.isEmpty(page.getRecords())) return result;
        List<BizMeetingRoomOrderVO> bizMeetingRoomOrderVOS = BeanUtil.copyToList(page.getRecords(), BizMeetingRoomOrderVO.class);
        bizMeetingRoomOrderVOS.stream().forEach(x->{
            List<String> participantsList = bizRelationService.getRelationTargetIdListByObjectIdAndCategory(x.getId(),BizRelationCategoryEnum.BIZ_MEETING_ORDER_USER.getValue());
            List<BizOAFile> bizOAFiles = bizOAFileService.listByParentId(x.getId());
            String name = userList.stream().filter(y -> ObjectUtil.contains(participantsList, y.getId())).map(BizUser::getName).collect(Collectors.joining(","));
            x.setParticipants(name);
            x.setUserIds(participantsList);
            x.setMeetingFiles(bizOAFiles);
        });
        result.setRecords(bizMeetingRoomOrderVOS);
        result.setTotal(page.getTotal());
        result.setSize(page.getSize());
        result.setCurrent(page.getCurrent());
        result.setPages(page.getPages());
        return result;
    }

    /**
     * 查询会议室是否预约
     */
    private void  isOrder(String roomId, Date startTime,Date endTime){
        QueryWrapper<BizMeetingOrder> bizMeetingOrderQueryWrapper = new QueryWrapper<>();
        bizMeetingOrderQueryWrapper.lambda().eq(BizMeetingOrder::getRoomId,roomId)
                .and(i -> i.ge(BizMeetingOrder::getMeetingStartTime,startTime)
                        .le(BizMeetingOrder::getMeetingEndTime,endTime))
                .or()
                .and(i -> i.le(BizMeetingOrder::getMeetingStartTime,startTime)
                        .ge(BizMeetingOrder::getMeetingEndTime,endTime));
        if (this.count(bizMeetingOrderQueryWrapper) > 0) {
            throw new CommonException("本会议室此时间段已存在预定会议，不可预定");
        }
    }
}
