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
package vip.xiaonuo.biz.modular.officesuppliesreceive.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.officesupplies.service.BizOfficeSuppliesService;
import vip.xiaonuo.biz.modular.officesuppliesreceive.param.*;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.officesuppliesreceive.entity.BizOfficeSuppliesReceive;
import vip.xiaonuo.biz.modular.officesuppliesreceive.mapper.BizOfficeSuppliesReceiveMapper;
import vip.xiaonuo.biz.modular.officesuppliesreceive.service.BizOfficeSuppliesReceiveService;

import java.util.List;

/**
 * 办公用品领用Service接口实现类
 *
 * @author wsx
 * @date  2025/01/23 11:43
 **/
@Service
public class BizOfficeSuppliesReceiveServiceImpl extends ServiceImpl<BizOfficeSuppliesReceiveMapper, BizOfficeSuppliesReceive> implements BizOfficeSuppliesReceiveService {

    @Resource
    private BizOfficeSuppliesService bizOfficeSuppliesService;

    @Override
    public Page<BizOfficeSuppliesReceive> page(BizOfficeSuppliesReceivePageParam bizOfficeSuppliesReceivePageParam) {
        QueryWrapper<BizOfficeSuppliesReceive> queryWrapper = new QueryWrapper<BizOfficeSuppliesReceive>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizOfficeSuppliesReceivePageParam.getSortField(), bizOfficeSuppliesReceivePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizOfficeSuppliesReceivePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizOfficeSuppliesReceivePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizOfficeSuppliesReceivePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizOfficeSuppliesReceive::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizOfficeSuppliesReceiveAddParam bizOfficeSuppliesReceiveAddParam) {
        BizOfficeSuppliesReceive bizOfficeSuppliesReceive = BeanUtil.toBean(bizOfficeSuppliesReceiveAddParam, BizOfficeSuppliesReceive.class);
        bizOfficeSuppliesReceive.setReceiveStatus(0);
        bizOfficeSuppliesService.operateStock(bizOfficeSuppliesReceive.getOfficeSuppliesId(), 0, bizOfficeSuppliesReceive.getReceiveNum());
        this.save(bizOfficeSuppliesReceive);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizOfficeSuppliesReceiveEditParam bizOfficeSuppliesReceiveEditParam) {
        BizOfficeSuppliesReceive bizOfficeSuppliesReceive = queryEntity(bizOfficeSuppliesReceiveEditParam.getId());
        if (!bizOfficeSuppliesReceive.getReceiveStatus().equals(0)){
            throw new CommonException("办公用品领用状态已审核，不能重复审批");
        }
        if (bizOfficeSuppliesReceiveEditParam.getReceiveStatus().equals(1)){
            bizOfficeSuppliesReceive.setReceiveStatus(1);
        }else{
            bizOfficeSuppliesReceive.setReceiveStatus(2);
            bizOfficeSuppliesService.operateStock(bizOfficeSuppliesReceive.getOfficeSuppliesId(), 1, bizOfficeSuppliesReceive.getReceiveNum());
        }
        if (ObjectUtil.isNotEmpty(bizOfficeSuppliesReceiveEditParam.getAuditOpinion())){
            bizOfficeSuppliesReceive.setAuditOpinion(bizOfficeSuppliesReceiveEditParam.getAuditOpinion());
        }
        bizOfficeSuppliesReceive.setAuditId(StpLoginUserUtil.getLoginUser().getId());
        this.updateById(bizOfficeSuppliesReceive);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizOfficeSuppliesReceiveIdParam> bizOfficeSuppliesReceiveIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizOfficeSuppliesReceiveIdParamList, BizOfficeSuppliesReceiveIdParam::getId));
    }


    @Override
    public BizOfficeSuppliesReceive detail(BizOfficeSuppliesReceiveIdParam bizOfficeSuppliesReceiveIdParam) {
        return this.queryEntity(bizOfficeSuppliesReceiveIdParam.getId());
    }

    @Override
    public BizOfficeSuppliesReceive queryEntity(String id) {
        BizOfficeSuppliesReceive bizOfficeSuppliesReceive = this.getById(id);
        if(ObjectUtil.isEmpty(bizOfficeSuppliesReceive)) {
            throw new CommonException("办公用品领用不存在，id值为：{}", id);
        }
        return bizOfficeSuppliesReceive;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void approval(BizOfficeSuppliesReceiveApproveParam bizOfficeSuppliesReceiveApproveParam) {
        BizOfficeSuppliesReceive bizOfficeSuppliesReceive = queryEntity(bizOfficeSuppliesReceiveApproveParam.getId());
        if (!bizOfficeSuppliesReceive.getReceiveStatus().equals(0)){
            throw new CommonException("办公用品领用状态已审核，不能重复审批");
        }
        if (bizOfficeSuppliesReceiveApproveParam.getApproveResult().equals(1)){
            bizOfficeSuppliesReceive.setReceiveStatus(1);
        }else{
            bizOfficeSuppliesReceive.setReceiveStatus(2);
            bizOfficeSuppliesService.operateStock(bizOfficeSuppliesReceive.getOfficeSuppliesId(), 1, bizOfficeSuppliesReceive.getReceiveNum());
        }
        if (ObjectUtil.isNotEmpty(bizOfficeSuppliesReceiveApproveParam.getApproveOpinion())){
            bizOfficeSuppliesReceive.setAuditOpinion(bizOfficeSuppliesReceiveApproveParam.getApproveOpinion());
        }
        bizOfficeSuppliesReceive.setAuditId(StpLoginUserUtil.getLoginUser().getId());
        this.updateById(bizOfficeSuppliesReceive);
    }

}
