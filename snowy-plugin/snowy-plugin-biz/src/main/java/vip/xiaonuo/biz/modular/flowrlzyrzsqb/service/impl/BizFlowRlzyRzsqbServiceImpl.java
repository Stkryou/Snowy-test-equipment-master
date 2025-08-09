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
package vip.xiaonuo.biz.modular.flowrlzyrzsqb.service.impl;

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
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity.BizFlowRlzyRzsqb;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.mapper.BizFlowRlzyRzsqbMapper;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.BizFlowRlzyRzsqbAddParam;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.BizFlowRlzyRzsqbEditParam;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.BizFlowRlzyRzsqbIdParam;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.BizFlowRlzyRzsqbPageParam;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.service.BizFlowRlzyRzsqbService;
import vip.xiaonuo.sys.api.SysOrgApi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 工作流-人力资源-入职申请表Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/24 11:27
 **/
@Service
public class BizFlowRlzyRzsqbServiceImpl extends ServiceImpl<BizFlowRlzyRzsqbMapper, BizFlowRlzyRzsqb> implements BizFlowRlzyRzsqbService {


    @Autowired
    private SysOrgApi sysOrgApi;

    @Override
    public Page<BizFlowRlzyRzsqb> page(BizFlowRlzyRzsqbPageParam bizFlowRlzyRzsqbPageParam) {
        QueryWrapper<BizFlowRlzyRzsqb> queryWrapper = new QueryWrapper<BizFlowRlzyRzsqb>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizFlowRlzyRzsqbPageParam.getGz())) {
            queryWrapper.lambda().like(BizFlowRlzyRzsqb::getGz, bizFlowRlzyRzsqbPageParam.getGz());
        }
        if(ObjectUtil.isNotEmpty(bizFlowRlzyRzsqbPageParam.getXm())) {
            queryWrapper.lambda().like(BizFlowRlzyRzsqb::getXm, bizFlowRlzyRzsqbPageParam.getXm());
        }
        if(ObjectUtil.isAllNotEmpty(bizFlowRlzyRzsqbPageParam.getSortField(), bizFlowRlzyRzsqbPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFlowRlzyRzsqbPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFlowRlzyRzsqbPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFlowRlzyRzsqbPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFlowRlzyRzsqb::getId);
        }
        Page<BizFlowRlzyRzsqb> page =  this.page(CommonPageRequest.defaultPage(), queryWrapper);
        try{
            // 1. 直接收集 bm -> record 的映射，方便后续处理
            Map<String, BizFlowRlzyRzsqb> recordMap = page.getRecords().stream()
                    .collect(Collectors.toMap(
                            record -> Objects.toString(record.getBm(), "").replaceAll("\\D", ""), // userId
                            record -> record,
                            (existing, replacement) -> existing // 有重复key时保留第一个
                    ));

            // 2. 查询机构列表
            List<JSONObject> orgList = sysOrgApi.orgListByIdList(new ArrayList<>(recordMap.keySet()));

            // 3. 直接赋值
            orgList.forEach(user -> {
                String orgId = user.getStr("id");
                String name = user.getStr("name");
                BizFlowRlzyRzsqb record = recordMap.get(orgId);
                if (record != null) {
                    record.setBm(name);
                }else{
                    record.setBm("");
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
    public void add(BizFlowRlzyRzsqbAddParam bizFlowRlzyRzsqbAddParam) {
        BizFlowRlzyRzsqb bizFlowRlzyRzsqb = BeanUtil.toBean(bizFlowRlzyRzsqbAddParam, BizFlowRlzyRzsqb.class);
        this.save(bizFlowRlzyRzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFlowRlzyRzsqbEditParam bizFlowRlzyRzsqbEditParam) {
        BizFlowRlzyRzsqb bizFlowRlzyRzsqb = this.queryEntity(bizFlowRlzyRzsqbEditParam.getId());
        BeanUtil.copyProperties(bizFlowRlzyRzsqbEditParam, bizFlowRlzyRzsqb);
        this.updateById(bizFlowRlzyRzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFlowRlzyRzsqbIdParam> bizFlowRlzyRzsqbIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFlowRlzyRzsqbIdParamList, BizFlowRlzyRzsqbIdParam::getId));
    }

    @Override
    public BizFlowRlzyRzsqb detail(BizFlowRlzyRzsqbIdParam bizFlowRlzyRzsqbIdParam) {
        return this.queryEntity(bizFlowRlzyRzsqbIdParam.getId());
    }

    @Override
    public BizFlowRlzyRzsqb queryEntity(String id) {
        BizFlowRlzyRzsqb bizFlowRlzyRzsqb = this.getById(id);
        if(ObjectUtil.isEmpty(bizFlowRlzyRzsqb)) {
            throw new CommonException("工作流-人力资源-入职申请表不存在，id值为：{}", id);
        }
        return bizFlowRlzyRzsqb;
    }

}
