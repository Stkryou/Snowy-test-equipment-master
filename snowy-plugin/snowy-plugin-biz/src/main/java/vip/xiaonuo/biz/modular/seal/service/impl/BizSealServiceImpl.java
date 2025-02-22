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
package vip.xiaonuo.biz.modular.seal.service.impl;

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
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.biz.modular.seal.mapper.BizSealMapper;
import vip.xiaonuo.biz.modular.seal.param.BizSealAddParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealEditParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealIdParam;
import vip.xiaonuo.biz.modular.seal.param.BizSealPageParam;
import vip.xiaonuo.biz.modular.seal.service.BizSealService;

import java.util.List;

/**
 * 印章管理Service接口实现类
 *
 * @author wsx
 * @date  2025/01/24 14:38
 **/
@Service
public class BizSealServiceImpl extends ServiceImpl<BizSealMapper, BizSeal> implements BizSealService {

    @Resource
    private BizOAFileService bizOAFileService;

    @Override
    public Page<BizSeal> page(BizSealPageParam bizSealPageParam) {
        QueryWrapper<BizSeal> queryWrapper = new QueryWrapper<BizSeal>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizSealPageParam.getSortField(), bizSealPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSealPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSealPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSealPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSeal::getId);
        }
        if(ObjectUtil.isNotEmpty(bizSealPageParam.getSearchKey())){
            queryWrapper.lambda().like(BizSeal::getSealName, bizSealPageParam.getSearchKey()).or()
                    .like(BizSeal::getSealManager, bizSealPageParam.getSearchKey());
        }

        Page<BizSeal> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(item -> {
            item.setSealFiles(bizOAFileService.listByParentId(item.getId()));
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSealAddParam bizSealAddParam) {
        BizSeal bizSeal = BeanUtil.toBean(bizSealAddParam, BizSeal.class);
        this.save(bizSeal);
        if (CollUtil.isNotEmpty(bizSealAddParam.getSealFiles())){
            for (BizOAFile carAnnex : bizSealAddParam.getSealFiles()) {
                carAnnex.setParentId(bizSeal.getId());
            }
            bizOAFileService.saveBatch(bizSealAddParam.getSealFiles());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSealEditParam bizSealEditParam) {
        BizSeal bizSeal = this.queryEntity(bizSealEditParam.getId());
        BeanUtil.copyProperties(bizSealEditParam, bizSeal);
        this.updateById(bizSeal);
        if (CollUtil.isNotEmpty(bizSealEditParam.getSealFiles())){
            bizOAFileService.removeByParentId(bizSeal.getId());
            for (BizOAFile carAnnex : bizSealEditParam.getSealFiles()) {
                carAnnex.setParentId(bizSeal.getId());
                carAnnex.setId(null);
            }
            bizOAFileService.saveBatch(bizSealEditParam.getSealFiles());
        }else {
            bizOAFileService.removeByParentId(bizSeal.getId());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSealIdParam> bizSealIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSealIdParamList, BizSealIdParam::getId));
    }

    @Override
    public BizSeal detail(BizSealIdParam bizSealIdParam) {
        BizSeal bizSeal = this.queryEntity(bizSealIdParam.getId());
        bizSeal.setSealFiles(bizOAFileService.listByParentId(bizSeal.getId()));
        return bizSeal;
    }

    @Override
    public BizSeal queryEntity(String id) {
        BizSeal bizSeal = this.getById(id);
        if(ObjectUtil.isEmpty(bizSeal)) {
            throw new CommonException("印章管理不存在，id值为：{}", id);
        }
        return bizSeal;
    }

}
