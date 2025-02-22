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
package vip.xiaonuo.wms.modular.smaterial.service.impl;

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
import vip.xiaonuo.biz.api.BizAutoinsApi;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.wms.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.wms.modular.smaterial.mapper.WmsMaterialMapper;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialAddParam;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialEditParam;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialIdParam;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialPageParam;
import vip.xiaonuo.wms.modular.smaterial.service.WmsMaterialService;

import java.util.List;

/**
 * 物料档案Service接口实现类
 *
 * @author qf
 * @date  2025/02/21 16:23
 **/
@Service
public class WmsMaterialServiceImpl extends ServiceImpl<WmsMaterialMapper, WmsMaterial> implements WmsMaterialService {

    @Resource
    BizAutoinsApi bizAutoinsApi;

    @Override
    public Page<WmsMaterial> page(WmsMaterialPageParam wmsMaterialPageParam) {
        QueryWrapper<WmsMaterial> queryWrapper = new QueryWrapper<WmsMaterial>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(wmsMaterialPageParam.getMaterialCode())) {
            queryWrapper.lambda().like(WmsMaterial::getMaterialCode, wmsMaterialPageParam.getMaterialCode());
        }
        if(ObjectUtil.isNotEmpty(wmsMaterialPageParam.getServiceArea())) {
            queryWrapper.lambda().eq(WmsMaterial::getServiceArea, wmsMaterialPageParam.getServiceArea());
        }
        if(ObjectUtil.isNotEmpty(wmsMaterialPageParam.getMaterialType())) {
            queryWrapper.lambda().eq(WmsMaterial::getMaterialType, wmsMaterialPageParam.getMaterialType());
        }
        if(ObjectUtil.isNotEmpty(wmsMaterialPageParam.getMaterialName())) {
            queryWrapper.lambda().like(WmsMaterial::getMaterialName, wmsMaterialPageParam.getMaterialName());
        }
        if(ObjectUtil.isNotEmpty(wmsMaterialPageParam.getMaterialBarCode())) {
            queryWrapper.lambda().eq(WmsMaterial::getMaterialBarCode, wmsMaterialPageParam.getMaterialBarCode());
        }
        if(ObjectUtil.isNotEmpty(wmsMaterialPageParam.getEnterpriseProperty())) {
            queryWrapper.lambda().eq(WmsMaterial::getEnterpriseProperty, wmsMaterialPageParam.getEnterpriseProperty());
        }
        if(ObjectUtil.isAllNotEmpty(wmsMaterialPageParam.getSortField(), wmsMaterialPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(wmsMaterialPageParam.getSortOrder());
            queryWrapper.orderBy(true, wmsMaterialPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(wmsMaterialPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(WmsMaterial::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(WmsMaterialAddParam wmsMaterialAddParam) {
        WmsMaterial wmsMaterial = BeanUtil.toBean(wmsMaterialAddParam, WmsMaterial.class);
        String code = bizAutoinsApi.getAutoIns("PR", false);
        wmsMaterial.setMaterialCode(code);
        this.save(wmsMaterial);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(WmsMaterialEditParam wmsMaterialEditParam) {
        WmsMaterial wmsMaterial = this.queryEntity(wmsMaterialEditParam.getId());
        BeanUtil.copyProperties(wmsMaterialEditParam, wmsMaterial);
        this.updateById(wmsMaterial);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<WmsMaterialIdParam> wmsMaterialIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(wmsMaterialIdParamList, WmsMaterialIdParam::getId));
    }

    @Override
    public WmsMaterial detail(WmsMaterialIdParam wmsMaterialIdParam) {
        return this.queryEntity(wmsMaterialIdParam.getId());
    }

    @Override
    public WmsMaterial queryEntity(String id) {
        WmsMaterial wmsMaterial = this.getById(id);
        if(ObjectUtil.isEmpty(wmsMaterial)) {
            throw new CommonException("物料档案不存在，id值为：{}", id);
        }
        return wmsMaterial;
    }

}
