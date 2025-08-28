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
package vip.xiaonuo.biz.modular.bxsqledger.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity.BizFlowRlzyRzsqb;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.bxsqledger.entity.BizBxsqLedger;
import vip.xiaonuo.biz.modular.bxsqledger.mapper.BizBxsqLedgerMapper;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerAddParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerEditParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerIdParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerPageParam;
import vip.xiaonuo.biz.modular.bxsqledger.service.BizBxsqLedgerService;
import vip.xiaonuo.sys.api.SysOrgApi;
import vip.xiaonuo.sys.api.SysUserApi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 报销台账Service接口实现类
 *
 * @author anran
 * @date  2025/08/28 10:53
 **/
@Service
public class BizBxsqLedgerServiceImpl extends ServiceImpl<BizBxsqLedgerMapper, BizBxsqLedger> implements BizBxsqLedgerService {


    @Autowired
    private SysUserApi sysUserApi;

    @Autowired
    private SysOrgApi sysOrgApi;

    @Override
    public Page<BizBxsqLedger> page(BizBxsqLedgerPageParam bizBxsqLedgerPageParam) {
        QueryWrapper<BizBxsqLedger> queryWrapper = new QueryWrapper<BizBxsqLedger>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizBxsqLedgerPageParam.getSortField(), bizBxsqLedgerPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizBxsqLedgerPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizBxsqLedgerPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizBxsqLedgerPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizBxsqLedger::getId);
        }
        Page<BizBxsqLedger> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        try{
            // 1. 直接收集 userId -> record 的映射，方便后续处理
            Map<String, BizBxsqLedger> recordMap = page.getRecords().stream()
                    .collect(Collectors.toMap(
                            record -> Objects.toString(record.getBxr(), "").replaceAll("\\D", ""),// userId
                            record -> record,
                            (existing, replacement) -> existing // 有重复key时保留第一个
                    ));

            // 2. 查询用户列表
                List<JSONObject> userList = sysUserApi.getUserListByIdListWithoutException(new ArrayList<>(recordMap.keySet()));

                // 3. 直接赋值用户姓名
                    userList.forEach(user -> {
                            String userId = user.getStr("id");
                            String name = user.getStr("name");
                            BizBxsqLedger record = recordMap.get(userId);
                            if (record != null) {
                                record.setBxr(name);
                            }
                    });

            // 4. 收集需要翻译的报销部门ID -> record 的映射
            Map<String, BizBxsqLedger> bxbmMap = page.getRecords().stream()
                    .collect(Collectors.toMap(
                            record -> Objects.toString(record.getBxbm(), "").replaceAll("\\D", ""),
                            record -> record,
                            (existing, replacement) -> existing
                    ));

            // 5. 查询报销部门列表
                List<JSONObject> bxbmOrgList = sysOrgApi.orgListByIdList(new ArrayList<>(bxbmMap.keySet()));

                // 6. 直接赋值报销部门名称
                    bxbmOrgList.forEach(org -> {
                            String orgId = org.getStr("id");
                            String name = org.getStr("name");
                            BizBxsqLedger record = bxbmMap.get(orgId);
                            if (record != null) {
                                record.setBxbm(name);
                            } else {
                                record.setBxbm("");
                            }
                    });

            // 7. 收集需要翻译的费用归属部门ID -> record 的映射
            Map<String, BizBxsqLedger> fyssbmMap = page.getRecords().stream()
                    .collect(Collectors.toMap(
                            record -> Objects.toString(record.getFyssbm(), "").replaceAll("\\D", ""),
                            record -> record,
                            (existing, replacement) -> existing
                    ));

            // 8. 查询费用归属部门列表
                List<JSONObject> fyssbmOrgList = sysOrgApi.orgListByIdList(new ArrayList<>(fyssbmMap.keySet()));

                // 9. 直接赋值费用归属部门名称
                    fyssbmOrgList.forEach(org -> {
                        if (org != null) {
                            String orgId = org.getStr("id");
                            String name = org.getStr("name");
                            BizBxsqLedger record = fyssbmMap.get(orgId);
                            if (record != null) {
                                record.setFyssbm(name);
                            } else {
                                record.setFyssbm("");
                            }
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
    public void add(BizBxsqLedgerAddParam bizBxsqLedgerAddParam) {
        BizBxsqLedger bizBxsqLedger = BeanUtil.toBean(bizBxsqLedgerAddParam, BizBxsqLedger.class);
        this.save(bizBxsqLedger);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizBxsqLedgerEditParam bizBxsqLedgerEditParam) {
        BizBxsqLedger bizBxsqLedger = this.queryEntity(bizBxsqLedgerEditParam.getId());
        BeanUtil.copyProperties(bizBxsqLedgerEditParam, bizBxsqLedger);
        this.updateById(bizBxsqLedger);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizBxsqLedgerIdParam> bizBxsqLedgerIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizBxsqLedgerIdParamList, BizBxsqLedgerIdParam::getId));
    }

    @Override
    public BizBxsqLedger detail(BizBxsqLedgerIdParam bizBxsqLedgerIdParam) {
        return this.queryEntity(bizBxsqLedgerIdParam.getId());
    }

    @Override
    public BizBxsqLedger queryEntity(String id) {
        BizBxsqLedger bizBxsqLedger = this.getById(id);
        if(ObjectUtil.isEmpty(bizBxsqLedger)) {
            throw new CommonException("报销台账不存在，id值为：{}", id);
        }
        return bizBxsqLedger;
    }

}
