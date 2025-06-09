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
package vip.xiaonuo.mes.modular.materialinfo.service.impl;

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

import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.mes.modular.autoins.service.MesAutoinsService;
import vip.xiaonuo.mes.modular.materialinfo.entity.MaterialInfo;
import vip.xiaonuo.mes.modular.materialinfo.mapper.MaterialInfoMapper;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoAddParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoEditParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoIdParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoPageParam;
import vip.xiaonuo.mes.modular.materialinfo.service.MaterialInfoService;


import java.util.List;

/**
 * 物料信息Service接口实现类
 *
 * @author yong
 * @date  2025/01/02 11:15
 **/
@Service
public class MaterialInfoServiceImpl extends ServiceImpl<MaterialInfoMapper, MaterialInfo> implements MaterialInfoService {

    @Resource
    private MesAutoinsService mesAutoinsService;

    @Override
    public Page<MaterialInfo> page(MaterialInfoPageParam materialInfoPageParam) {
        QueryWrapper<MaterialInfo> queryWrapper = new QueryWrapper<MaterialInfo>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getCategoryId())) {
            queryWrapper.lambda().like(MaterialInfo::getCategoryId, materialInfoPageParam.getCategoryId());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getProcessCode())){
            queryWrapper.lambda().like(MaterialInfo::getProcessCode, materialInfoPageParam.getProcessCode());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getFlowCode())){
            queryWrapper.lambda().like(MaterialInfo::getFlowCode, materialInfoPageParam.getFlowCode());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getMaterialCode())) {
            queryWrapper.lambda().like(MaterialInfo::getMaterialCode, materialInfoPageParam.getMaterialCode());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getMaterialName())) {
            queryWrapper.lambda().like(MaterialInfo::getMaterialName, materialInfoPageParam.getMaterialName());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getMaterialSpec())) {
            queryWrapper.lambda().like(MaterialInfo::getMaterialSpec, materialInfoPageParam.getMaterialSpec());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getEnabled())) {
            queryWrapper.lambda().eq(MaterialInfo::getEnabled, materialInfoPageParam.getEnabled());
        }
        if(ObjectUtil.isAllNotEmpty(materialInfoPageParam.getSortField(), materialInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(materialInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, materialInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(materialInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MaterialInfo::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(MaterialInfoAddParam materialInfoAddParam) {
        MaterialInfo materialInfo = BeanUtil.toBean(materialInfoAddParam, MaterialInfo.class);
        materialInfo.setMaterialCode(mesAutoinsService.getAutoIns("MA",false));
        this.save(materialInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(MaterialInfoEditParam materialInfoEditParam) {
        MaterialInfo materialInfo = this.queryEntity(materialInfoEditParam.getId());
        BeanUtil.copyProperties(materialInfoEditParam, materialInfo);
        this.updateById(materialInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<MaterialInfoIdParam> materialInfoIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(materialInfoIdParamList, MaterialInfoIdParam::getId));
    }

    @Override
    public MaterialInfo detail(MaterialInfoIdParam materialInfoIdParam) {
        return this.queryEntity(materialInfoIdParam.getId());
    }

    @Override
    public MaterialInfo queryEntity(String id) {
        MaterialInfo materialInfo = this.getById(id);
        if(ObjectUtil.isEmpty(materialInfo)) {
            throw new CommonException("物料信息不存在，id值为：{}", id);
        }
        return materialInfo;
    }

    public List<MaterialInfo> list(MaterialInfoPageParam materialInfoPageParam){
        QueryWrapper<MaterialInfo> queryWrapper = new QueryWrapper<MaterialInfo>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getCategoryId())) {
            queryWrapper.lambda().like(MaterialInfo::getCategoryId, materialInfoPageParam.getCategoryId());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getMaterialCode())) {
            queryWrapper.lambda().like(MaterialInfo::getMaterialCode, materialInfoPageParam.getMaterialCode());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getMaterialName())) {
            queryWrapper.lambda().like(MaterialInfo::getMaterialName, materialInfoPageParam.getMaterialName());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getMaterialSpec())) {
            queryWrapper.lambda().like(MaterialInfo::getMaterialSpec, materialInfoPageParam.getMaterialSpec());
        }
        if(ObjectUtil.isNotEmpty(materialInfoPageParam.getEnabled())) {
            queryWrapper.lambda().eq(MaterialInfo::getEnabled, materialInfoPageParam.getEnabled());
        }
        if(ObjectUtil.isAllNotEmpty(materialInfoPageParam.getSortField(), materialInfoPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(materialInfoPageParam.getSortOrder());
            queryWrapper.orderBy(true, materialInfoPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(materialInfoPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MaterialInfo::getSortCode);
        }
        return this.list(queryWrapper);
    }
}
