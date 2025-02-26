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
package vip.xiaonuo.biz.modular.contract.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.contract.entity.BizContract;
import vip.xiaonuo.biz.modular.contract.mapper.BizContractMapper;
import vip.xiaonuo.biz.modular.contract.param.BizContractAddParam;
import vip.xiaonuo.biz.modular.contract.param.BizContractEditParam;
import vip.xiaonuo.biz.modular.contract.param.BizContractIdParam;
import vip.xiaonuo.biz.modular.contract.param.BizContractPageParam;
import vip.xiaonuo.biz.modular.contract.service.BizContractService;

import java.util.List;

/**
 * 合同管理Service接口实现类
 *
 * @author wsx
 * @date  2025/02/12 14:45
 **/
@Service
public class BizContractServiceImpl extends ServiceImpl<BizContractMapper, BizContract> implements BizContractService {

    @Resource
    private BizOAFileService bizOAFileService;

    @Resource
    private BizUserService bizUserService;

    @Override
    public Page<BizContract> page(BizContractPageParam bizContractPageParam) {
        QueryWrapper<BizContract> queryWrapper = new QueryWrapper<BizContract>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizContractPageParam.getSortField(), bizContractPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizContractPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizContractPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizContractPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizContract::getId);
        }
        if (ObjectUtil.isNotEmpty(bizContractPageParam.getUserName())){
            List<BizUser> list = bizUserService.list(new QueryWrapper<BizUser>().lambda().like(BizUser::getName, bizContractPageParam.getUserName()));
            if (CollUtil.isNotEmpty(list)){
                queryWrapper.lambda().in(BizContract::getUserId, CollUtil.getFieldValues(list, "id", String.class));
            }else {
                return new Page<>();
            }
        }
        if (ObjectUtil.isNotEmpty(bizContractPageParam.getContractType())){
            queryWrapper.lambda().eq(BizContract::getContractType, bizContractPageParam.getContractType());
        }
        if (ObjectUtil.isAllNotEmpty(bizContractPageParam.getSignStartTime(), bizContractPageParam.getSignEndTime())){
            queryWrapper.lambda().between(BizContract::getSignTime, bizContractPageParam.getSignStartTime(),bizContractPageParam.getSignEndTime());
        }
        Page<BizContract> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(bizContract -> {
            List<BizOAFile> fileList = bizOAFileService.listByParentId(bizContract.getId());
            if (CollUtil.isNotEmpty(fileList)){
                bizContract.setContractUrl(fileList);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizContractAddParam bizContractAddParam) {
        if(bizContractAddParam.getContractStartTime().compareTo(bizContractAddParam.getContractEndTime()) >0) throw new CommonException("合同生效日期不允许晚于合同结束日期!");
        if(bizContractAddParam.getContractStartTime().compareTo(bizContractAddParam.getSignTime()) < 0) throw new CommonException("合同生效日期不允许早于合同签订日期!");
        BizContract bizContract = BeanUtil.toBean(bizContractAddParam, BizContract.class);
        this.save(bizContract);
        if (CollUtil.isNotEmpty(bizContractAddParam.getContractUrl())){
            if (ObjectUtil.isNotEmpty(bizContractAddParam.getContractUrl())){
                for (BizOAFile contract : bizContractAddParam.getContractUrl()) {
                    contract.setParentId(bizContract.getId());
                }
                bizOAFileService.saveBatch(bizContractAddParam.getContractUrl());
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizContractEditParam bizContractEditParam) {
        if(bizContractEditParam.getContractStartTime().compareTo(bizContractEditParam.getContractEndTime()) >0) throw new CommonException("合同生效日期不允许晚于合同结束日期!");
        if(bizContractEditParam.getContractStartTime().compareTo(bizContractEditParam.getSignTime()) < 0) throw new CommonException("合同生效日期不允许早于合同签订日期!");
        BizContract bizContract = this.queryEntity(bizContractEditParam.getId());
        BeanUtil.copyProperties(bizContractEditParam, bizContract);
        this.updateById(bizContract);
        if (CollUtil.isNotEmpty(bizContractEditParam.getContractUrl())){
            bizOAFileService.removeByParentId(bizContract.getId());
            if (ObjectUtil.isNotEmpty(bizContractEditParam.getContractUrl())){
                for (BizOAFile contract : bizContractEditParam.getContractUrl()) {
                    contract.setParentId(bizContract.getId());
                }
                bizOAFileService.saveBatch(bizContractEditParam.getContractUrl());
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizContractIdParam> bizContractIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizContractIdParamList, BizContractIdParam::getId));
    }

    @Override
    public BizContract detail(BizContractIdParam bizContractIdParam) {
        return this.queryEntity(bizContractIdParam.getId());
    }

    @Override
    public BizContract queryEntity(String id) {
        BizContract bizContract = this.getById(id);
        if(ObjectUtil.isEmpty(bizContract)) {
            throw new CommonException("合同管理不存在，id值为：{}", id);
        }
        List<BizOAFile> bizOAFiles = bizOAFileService.listByParentId(bizContract.getId());
        if (CollUtil.isNotEmpty(bizOAFiles)){
            bizContract.setContractUrl(bizOAFiles);
        }
        return bizContract;
    }

}
