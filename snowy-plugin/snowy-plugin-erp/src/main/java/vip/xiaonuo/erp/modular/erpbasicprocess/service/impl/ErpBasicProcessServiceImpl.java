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
package vip.xiaonuo.erp.modular.erpbasicprocess.service.impl;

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
import vip.xiaonuo.erp.modular.erpbasicprocess.entity.ErpBasicProcess;
import vip.xiaonuo.erp.modular.erpbasicprocess.mapper.ErpBasicProcessMapper;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessAddParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessEditParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessIdParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessPageParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.service.ErpBasicProcessService;

import java.util.List;

/**
 * ERP基础数据生产工序表Service接口实现类
 *
 * @author zhangp
 * @date  2025/04/28 17:10
 **/
@Service
public class ErpBasicProcessServiceImpl extends ServiceImpl<ErpBasicProcessMapper, ErpBasicProcess> implements ErpBasicProcessService {


    @Override
    public Page<ErpBasicProcess> page(ErpBasicProcessPageParam erpBasicProcessPageParam) {
        QueryWrapper<ErpBasicProcess> queryWrapper = new QueryWrapper<ErpBasicProcess>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(erpBasicProcessPageParam.getNumber())) {
            queryWrapper.lambda().eq(ErpBasicProcess::getNumber, erpBasicProcessPageParam.getNumber());
        }
        if(ObjectUtil.isNotEmpty(erpBasicProcessPageParam.getName())) {
            queryWrapper.lambda().like(ErpBasicProcess::getName, erpBasicProcessPageParam.getName());
        }
        if(ObjectUtil.isAllNotEmpty(erpBasicProcessPageParam.getSortField(), erpBasicProcessPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(erpBasicProcessPageParam.getSortOrder());
            queryWrapper.orderBy(true, erpBasicProcessPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(erpBasicProcessPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(ErpBasicProcess::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(ErpBasicProcessAddParam erpBasicProcessAddParam) {
        ErpBasicProcess erpBasicProcess = BeanUtil.toBean(erpBasicProcessAddParam, ErpBasicProcess.class);
        this.save(erpBasicProcess);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(ErpBasicProcessEditParam erpBasicProcessEditParam) {
        ErpBasicProcess erpBasicProcess = this.queryEntity(erpBasicProcessEditParam.getId());
        BeanUtil.copyProperties(erpBasicProcessEditParam, erpBasicProcess);
        this.updateById(erpBasicProcess);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<ErpBasicProcessIdParam> erpBasicProcessIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(erpBasicProcessIdParamList, ErpBasicProcessIdParam::getId));
    }

    @Override
    public ErpBasicProcess detail(ErpBasicProcessIdParam erpBasicProcessIdParam) {
        return this.queryEntity(erpBasicProcessIdParam.getId());
    }

    @Override
    public ErpBasicProcess queryEntity(String id) {
        ErpBasicProcess erpBasicProcess = this.getById(id);
        if(ObjectUtil.isEmpty(erpBasicProcess)) {
            throw new CommonException("ERP基础数据生产工序表不存在，id值为：{}", id);
        }
        return erpBasicProcess;
    }

}
