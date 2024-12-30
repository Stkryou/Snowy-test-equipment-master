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
package vip.xiaonuo.biz.modular.equipmentfile.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.equipmentfile.entity.BizEquipmentFile;
import vip.xiaonuo.biz.modular.equipmentfile.mapper.BizEquipmentFileMapper;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFileAddParam;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFileEditParam;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFileIdParam;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFilePageParam;
import vip.xiaonuo.biz.modular.equipmentfile.service.BizEquipmentFileService;

import java.util.List;

/**
 * 设备文件Service接口实现类
 *
 * @author wsx
 * @date  2024/12/28 13:49
 **/
@Service
public class BizEquipmentFileServiceImpl extends ServiceImpl<BizEquipmentFileMapper, BizEquipmentFile> implements BizEquipmentFileService {


    @Override
    public Page<BizEquipmentFile> page(BizEquipmentFilePageParam bizEquipmentFilePageParam) {
        QueryWrapper<BizEquipmentFile> queryWrapper = new QueryWrapper<BizEquipmentFile>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizEquipmentFilePageParam.getSortField(), bizEquipmentFilePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizEquipmentFilePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizEquipmentFilePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizEquipmentFilePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizEquipmentFile::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizEquipmentFileAddParam bizEquipmentFileAddParam) {
        BizEquipmentFile bizEquipmentFile = BeanUtil.toBean(bizEquipmentFileAddParam, BizEquipmentFile.class);
        this.save(bizEquipmentFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizEquipmentFileEditParam bizEquipmentFileEditParam) {
        BizEquipmentFile bizEquipmentFile = this.queryEntity(bizEquipmentFileEditParam.getId());
        BeanUtil.copyProperties(bizEquipmentFileEditParam, bizEquipmentFile);
        this.updateById(bizEquipmentFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizEquipmentFileIdParam> bizEquipmentFileIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizEquipmentFileIdParamList, BizEquipmentFileIdParam::getId));
    }

    @Override
    public BizEquipmentFile detail(BizEquipmentFileIdParam bizEquipmentFileIdParam) {
        return this.queryEntity(bizEquipmentFileIdParam.getId());
    }

    @Override
    public BizEquipmentFile queryEntity(String id) {
        BizEquipmentFile bizEquipmentFile = this.getById(id);
        if(ObjectUtil.isEmpty(bizEquipmentFile)) {
            throw new CommonException("设备文件不存在，id值为：{}", id);
        }
        return bizEquipmentFile;
    }

}
