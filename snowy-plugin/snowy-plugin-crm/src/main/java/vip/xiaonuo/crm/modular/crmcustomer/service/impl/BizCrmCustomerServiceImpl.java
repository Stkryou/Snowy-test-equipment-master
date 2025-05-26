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
package vip.xiaonuo.crm.modular.crmcustomer.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.pojo.SaBaseLoginUser;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.biz.api.BizOrgApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.crm.modular.crmcustomer.entity.BizCrmCustomer;
import vip.xiaonuo.crm.modular.crmcustomer.mapper.BizCrmCustomerMapper;
import vip.xiaonuo.crm.modular.crmcustomer.param.*;
import vip.xiaonuo.crm.modular.crmcustomer.service.BizCrmCustomerService;
import vip.xiaonuo.sys.api.SysUserApi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * 客户档案Service接口实现类
 *
 * @author yjy
 * @date  2025/02/21 17:14
 **/
@Service
public class BizCrmCustomerServiceImpl extends ServiceImpl<BizCrmCustomerMapper, BizCrmCustomer> implements BizCrmCustomerService {
    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Resource
    SysUserApi sysUserApi;

    @Override
    public Page<BizCrmCustomer> page(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        QueryWrapper<BizCrmCustomer> queryWrapper = new QueryWrapper<BizCrmCustomer>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerType())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerType, bizCrmCustomerPageParam.getCustomerType());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerName())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerName, bizCrmCustomerPageParam.getCustomerName());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerCode())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerCode, bizCrmCustomerPageParam.getCustomerCode());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getStatus())) {
            queryWrapper.lambda().like(BizCrmCustomer::getStatus, bizCrmCustomerPageParam.getStatus());
        }

        if(ObjectUtil.isAllNotEmpty(bizCrmCustomerPageParam.getSortField(), bizCrmCustomerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmCustomerPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmCustomerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmCustomerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmCustomer::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public Page<BizCrmCustomer> privateSeaPage(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        QueryWrapper<BizCrmCustomer> queryWrapper = new QueryWrapper<BizCrmCustomer>().checkSqlInjection();
        SaBaseLoginUser loginUser = StpLoginUserUtil.getLoginUser();
        queryWrapper.lambda().eq(BizCrmCustomer::getPersonInCharge, loginUser.getId());
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerType())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerType, bizCrmCustomerPageParam.getCustomerType());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerName())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerName, bizCrmCustomerPageParam.getCustomerName());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerCode())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerCode, bizCrmCustomerPageParam.getCustomerCode());
        }
        if(ObjectUtil.isAllNotEmpty(bizCrmCustomerPageParam.getSortField(), bizCrmCustomerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmCustomerPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmCustomerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmCustomerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmCustomer::getId);
        }

        Page<BizCrmCustomer> page =  this.page(CommonPageRequest.defaultPage(), queryWrapper);
        try{

            //获取负责人ID列表
            List<String> idList = new ArrayList<>();
            page.getRecords().forEach(bizCrmCustomer -> {
                if(!idList.contains(bizCrmCustomer.getPersonInCharge())){
                    idList.add(bizCrmCustomer.getPersonInCharge());
                }
            });
            //获取用户id,name键值对
            List<JSONObject> userList = sysUserApi.getUserListByIdListWithoutException(idList);
            HashMap<String, String> hashMap = new HashMap<>();

            userList.forEach(user -> {
                hashMap.put(user.getStr("id"), user.getStr("name"));
            });

            page.getRecords().forEach(bizCrmCustomer -> {
                if(hashMap.containsKey(bizCrmCustomer.getPersonInCharge())){
                    bizCrmCustomer.setPersonInChargeName(hashMap.get(bizCrmCustomer.getPersonInCharge()));
                }

            });
        }catch (Exception e){
            e.printStackTrace();
            throw new CommonException("查询失败");
        }

        return page;
    }

    @Override
    public Page<BizCrmCustomer> publicSeaPage(BizCrmCustomerPageParam bizCrmCustomerPageParam) {
        QueryWrapper<BizCrmCustomer> queryWrapper = new QueryWrapper<BizCrmCustomer>().checkSqlInjection();
        queryWrapper.lambda().eq(BizCrmCustomer::getPersonInCharge, "0");
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerType())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerType, bizCrmCustomerPageParam.getCustomerType());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerName())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerName, bizCrmCustomerPageParam.getCustomerName());
        }
        if(ObjectUtil.isNotEmpty(bizCrmCustomerPageParam.getCustomerCode())) {
            queryWrapper.lambda().like(BizCrmCustomer::getCustomerCode, bizCrmCustomerPageParam.getCustomerCode());
        }
        if(ObjectUtil.isAllNotEmpty(bizCrmCustomerPageParam.getSortField(), bizCrmCustomerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCrmCustomerPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCrmCustomerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCrmCustomerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCrmCustomer::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCrmCustomerAddParam bizCrmCustomerAddParam) {
        BizCrmCustomer bizCrmCustomer = BeanUtil.toBean(bizCrmCustomerAddParam, BizCrmCustomer.class);
        bizCrmCustomer.setCustomerCode(bizAutoinsApi.getAutoIns("CM",false));
        if (ObjectUtil.isEmpty(bizCrmCustomerAddParam.getCustomerSeaType())){
            throw new CommonException("客户区域类型不能为空");
        }
        if (bizCrmCustomerAddParam.getCustomerSeaType().equals(0)){
            bizCrmCustomer.setPersonInCharge(StpLoginUserUtil.getLoginUser().getId());
        }else {
            bizCrmCustomer.setPersonInCharge("0");
        }
        this.save(bizCrmCustomer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCrmCustomerEditParam bizCrmCustomerEditParam) {
        BizCrmCustomer bizCrmCustomer = this.queryEntity(bizCrmCustomerEditParam.getId());
        BeanUtil.copyProperties(bizCrmCustomerEditParam, bizCrmCustomer);
        this.updateById(bizCrmCustomer);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCrmCustomerIdParamList, BizCrmCustomerIdParam::getId));
    }

    @Override
    public BizCrmCustomer detail(BizCrmCustomerIdParam bizCrmCustomerIdParam) {
        return this.queryEntity(bizCrmCustomerIdParam.getId());
    }

    @Override
    public BizCrmCustomer queryEntity(String id) {
        BizCrmCustomer bizCrmCustomer = this.getById(id);
        if(ObjectUtil.isEmpty(bizCrmCustomer)) {
            throw new CommonException("客户档案不存在，id值为：{}", id);
        }
        return bizCrmCustomer;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void putIntoPublicSea(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList) {
        List<BizCrmCustomer> bizCrmCustomers = this.listByIds(CollStreamUtil.toList(bizCrmCustomerIdParamList, BizCrmCustomerIdParam::getId));
        for (BizCrmCustomer bizCrmCustomer : bizCrmCustomers) {
            bizCrmCustomer.setPersonInCharge("0");
        }
        this.updateBatchById(bizCrmCustomers);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void receivePublicSea(List<BizCrmCustomerIdParam> bizCrmCustomerIdParamList) {
        List<BizCrmCustomer> bizCrmCustomers = this.listByIds(CollStreamUtil.toList(bizCrmCustomerIdParamList, BizCrmCustomerIdParam::getId));
        bizCrmCustomers.forEach(bizCrmCustomer -> {
            bizCrmCustomer.setPersonInCharge(StpLoginUserUtil.getLoginUser().getId());
        });
        this.updateBatchById(bizCrmCustomers);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void allocation(List<BizCrmCustomerAllocationParam> bizCrmCustomerAllocationParams) {
        List<BizCrmCustomer> bizCrmCustomers = this.listByIds(CollStreamUtil.toList(bizCrmCustomerAllocationParams, BizCrmCustomerAllocationParam::getId));
        bizCrmCustomers.forEach(bizCrmCustomer -> {
            bizCrmCustomer.setPersonInCharge(bizCrmCustomerAllocationParams.get(0).getAllocationPerson());
        });
        this.updateBatchById(bizCrmCustomers);
    }

    public List<BizCrmCustomer>  list(){
        return this.list(new QueryWrapper<BizCrmCustomer>().lambda().eq(BizCrmCustomer::getStatus,1));
    }

    @Override
    public List<BizCrmCustomer> privateSeaList() {
        String currentUserId = StpLoginUserUtil.getLoginUser().getId();
        QueryWrapper<BizCrmCustomer> bizCrmCustomerQueryWrapper = new QueryWrapper<>();
        bizCrmCustomerQueryWrapper.lambda().eq(BizCrmCustomer::getPersonInCharge,currentUserId);
        bizCrmCustomerQueryWrapper.lambda().eq(BizCrmCustomer::getStatus,1);
        return this.list(bizCrmCustomerQueryWrapper);
    }
}
