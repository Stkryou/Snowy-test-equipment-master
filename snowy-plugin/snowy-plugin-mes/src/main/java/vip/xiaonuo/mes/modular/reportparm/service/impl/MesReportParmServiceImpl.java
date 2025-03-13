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
package vip.xiaonuo.mes.modular.reportparm.service.impl;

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
import vip.xiaonuo.mes.modular.reportparm.entity.MesReportParm;
import vip.xiaonuo.mes.modular.reportparm.mapper.MesReportParmMapper;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmAddParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmEditParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmIdParam;
import vip.xiaonuo.mes.modular.reportparm.param.MesReportParmPageParam;
import vip.xiaonuo.mes.modular.reportparm.service.MesReportParmService;

import java.util.List;

/**
 * 报表参数表Service接口实现类
 *
 * @author yong
 * @date  2025/03/07 16:11
 **/
@Service
public class MesReportParmServiceImpl extends ServiceImpl<MesReportParmMapper, MesReportParm> implements MesReportParmService {


    @Override
    public Page<MesReportParm> page(MesReportParmPageParam mesReportParmPageParam) {
        QueryWrapper<MesReportParm> queryWrapper = new QueryWrapper<MesReportParm>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(mesReportParmPageParam.getReportId())) {
            queryWrapper.lambda().eq(MesReportParm::getReportId, mesReportParmPageParam.getReportId());
        }
        if(ObjectUtil.isNotEmpty(mesReportParmPageParam.getParmCode())) {
            queryWrapper.lambda().eq(MesReportParm::getParmCode, mesReportParmPageParam.getParmCode());
        }
        if(ObjectUtil.isAllNotEmpty(mesReportParmPageParam.getSortField(), mesReportParmPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(mesReportParmPageParam.getSortOrder());
            queryWrapper.orderBy(true, mesReportParmPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(mesReportParmPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(MesReportParm::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(MesReportParmAddParam mesReportParmAddParam) {
        MesReportParm mesReportParm = BeanUtil.toBean(mesReportParmAddParam, MesReportParm.class);
        this.save(mesReportParm);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(MesReportParmEditParam mesReportParmEditParam) {
        MesReportParm mesReportParm = this.queryEntity(mesReportParmEditParam.getId());
        BeanUtil.copyProperties(mesReportParmEditParam, mesReportParm);
        this.updateById(mesReportParm);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<MesReportParmIdParam> mesReportParmIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(mesReportParmIdParamList, MesReportParmIdParam::getId));
    }

    @Override
    public MesReportParm detail(MesReportParmIdParam mesReportParmIdParam) {
        return this.queryEntity(mesReportParmIdParam.getId());
    }

    @Override
    public MesReportParm queryEntity(String id) {
        MesReportParm mesReportParm = this.getById(id);
        if(ObjectUtil.isEmpty(mesReportParm)) {
            throw new CommonException("报表参数表不存在，id值为：{}", id);
        }
        return mesReportParm;
    }

}
