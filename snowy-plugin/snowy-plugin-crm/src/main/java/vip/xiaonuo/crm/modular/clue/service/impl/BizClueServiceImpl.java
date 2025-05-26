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
package vip.xiaonuo.crm.modular.clue.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.crm.modular.clue.entity.BizClue;
import vip.xiaonuo.crm.modular.clue.mapper.BizClueMapper;
import vip.xiaonuo.crm.modular.clue.param.BizClueAddParam;
import vip.xiaonuo.crm.modular.clue.param.BizClueEditParam;
import vip.xiaonuo.crm.modular.clue.param.BizClueIdParam;
import vip.xiaonuo.crm.modular.clue.param.BizCluePageParam;
import vip.xiaonuo.crm.modular.clue.service.BizClueService;
import vip.xiaonuo.crm.modular.cluerecord.entity.BizCrmClueRecord;
import vip.xiaonuo.crm.modular.cluerecord.service.BizCrmClueRecordService;
import vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer;
import vip.xiaonuo.crm.modular.crmcustomer.param.BizCrmCustomerAddParam;
import vip.xiaonuo.crm.modular.crmcustomer.service.BizCrmCustomerService;
import vip.xiaonuo.sys.api.SysUserApi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 客户线索管理Service接口实现类
 *
 * @author yjy
 * @date  2025/02/21 17:16
 **/
@Service
public class BizClueServiceImpl extends ServiceImpl<BizClueMapper, BizClue> implements BizClueService {

    @Resource
    private BizCrmClueRecordService bizCrmClueRecordService;

    @Resource
    private BizCrmCustomerService bizCrmCustomerService;

    @Resource
    private SysUserApi sysUserApi;


    @Override
    public Page<BizClue> page(BizCluePageParam bizCluePageParam) {
        QueryWrapper<BizClue> queryWrapper = new QueryWrapper<BizClue>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCluePageParam.getClueName())) {
            queryWrapper.lambda().like(BizClue::getClueName, bizCluePageParam.getClueName());
        }
        if(ObjectUtil.isAllNotEmpty(bizCluePageParam.getSortField(), bizCluePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCluePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCluePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCluePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizClue::getId);
        }
        Page<BizClue> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        try{
            //获取负责人ID列表
            List<String> idList = new ArrayList<>();
            page.getRecords().forEach(bizClue -> {
                if(!idList.contains(bizClue.getPersonInCharge())){
                    idList.add(bizClue.getPersonInCharge());
                }
            });
            //获取用户id,name键值对
            List<JSONObject> userList = sysUserApi.getUserListByIdListWithoutException(idList);
            HashMap<String, String> hashMap = new HashMap<>();

            userList.forEach(user -> {
                hashMap.put(user.getStr("id"), user.getStr("name"));
            });

            page.getRecords().forEach(bizClue -> {
                if(hashMap.containsKey(bizClue.getPersonInCharge())){
                    bizClue.setPersonInChargeName(hashMap.get(bizClue.getPersonInCharge()));
                }

            });
        }catch (Exception e){
            e.printStackTrace();
            throw new CommonException("查询失败");
        }

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizClueAddParam bizClueAddParam) {
        BizClue bizClue = BeanUtil.toBean(bizClueAddParam, BizClue.class);
        this.save(bizClue);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizClueEditParam bizClueEditParam) {
        BizClue bizClue = this.queryEntity(bizClueEditParam.getId());
        BeanUtil.copyProperties(bizClueEditParam, bizClue);
        this.updateById(bizClue);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizClueIdParam> bizClueIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizClueIdParamList, BizClueIdParam::getId));
    }

    @Override
    public BizClue detail(BizClueIdParam bizClueIdParam) {
        BizClue bizClue = this.queryEntity(bizClueIdParam.getId());
        List<BizCrmClueRecord> bizCrmClueRecordList = bizCrmClueRecordService.getListByClueId(bizClue.getId());
        if (CollUtil.isNotEmpty(bizCrmClueRecordList)){
            bizClue.setBizCrmClueRecordList(bizCrmClueRecordList);
        }
        return bizClue;
    }

    @Override
    public BizClue queryEntity(String id) {
        BizClue bizClue = this.getById(id);
        if(ObjectUtil.isEmpty(bizClue)) {
            throw new CommonException("客户线索管理不存在，id值为：{}", id);
        }
        return bizClue;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void convertCustomer(List<BizClueIdParam> bizClueIdParam) {
        List<BizCrmCustomer> list = new ArrayList<>();
        for (BizClueIdParam clue : bizClueIdParam) {
            BizClue bizClue = queryEntity(clue.getId());
            if (bizClue.getConverted().equals(1)) continue;
            bizClue.setConverted(1);
            this.updateById(bizClue);
            BizCrmCustomer bizCrmCustomer = new BizCrmCustomer();
            bizCrmCustomer.setCustomerName(bizClue.getClueName());
            bizCrmCustomer.setContacts1(bizClue.getContract());
            bizCrmCustomer.setPhone1(bizClue.getPhone());
            bizCrmCustomer.setAddress(bizClue.getAddress());
            bizCrmCustomer.setPersonInCharge(bizClue.getPersonInCharge());
            list.add(bizCrmCustomer);
        }
        if(CollUtil.isNotEmpty(list)) bizCrmCustomerService.saveBatch(list);
    }

}
