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
package vip.xiaonuo.equipment.modular.iotconfig.service.impl;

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
import vip.xiaonuo.equipment.modular.iotconfig.entity.BizIotConfig;
import vip.xiaonuo.equipment.modular.iotconfig.mapper.BizIotConfigMapper;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigAddParam;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigEditParam;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigIdParam;
import vip.xiaonuo.equipment.modular.iotconfig.param.BizIotConfigPageParam;
import vip.xiaonuo.equipment.modular.iotconfig.service.BizIotConfigService;

import java.util.List;

/**
 * iot配置表Service接口实现类
 *
 * @author wsx
 * @date  2025/08/14 10:12
 **/
@Service
public class BizIotConfigServiceImpl extends ServiceImpl<BizIotConfigMapper, BizIotConfig> implements BizIotConfigService {


    @Override
    public Page<BizIotConfig> page(BizIotConfigPageParam bizIotConfigPageParam) {
        QueryWrapper<BizIotConfig> queryWrapper = new QueryWrapper<BizIotConfig>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizIotConfigPageParam.getSortField(), bizIotConfigPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizIotConfigPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizIotConfigPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizIotConfigPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizIotConfig::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizIotConfigAddParam bizIotConfigAddParam) {
        BizIotConfig bizIotConfig = BeanUtil.toBean(bizIotConfigAddParam, BizIotConfig.class);
        this.save(bizIotConfig);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizIotConfigEditParam bizIotConfigEditParam) {
        BizIotConfig bizIotConfig = this.queryEntity(bizIotConfigEditParam.getId());
        BeanUtil.copyProperties(bizIotConfigEditParam, bizIotConfig);
        this.updateById(bizIotConfig);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizIotConfigIdParam> bizIotConfigIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizIotConfigIdParamList, BizIotConfigIdParam::getId));
    }

    @Override
    public BizIotConfig detail(BizIotConfigIdParam bizIotConfigIdParam) {
        return this.queryEntity(bizIotConfigIdParam.getId());
    }

    @Override
    public BizIotConfig queryEntity(String id) {
        BizIotConfig bizIotConfig = this.getById(id);
        if(ObjectUtil.isEmpty(bizIotConfig)) {
            throw new CommonException("iot配置表不存在，id值为：{}", id);
        }
        return bizIotConfig;
    }

}
