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
package vip.xiaonuo.equipment.modular.autoins.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.equipment.modular.autoins.entity.BizAutoins;
import vip.xiaonuo.equipment.modular.autoins.mapper.BizAutoinsMapper;
import vip.xiaonuo.equipment.modular.autoins.param.BizAutoinsAddParam;
import vip.xiaonuo.equipment.modular.autoins.param.BizAutoinsEditParam;
import vip.xiaonuo.equipment.modular.autoins.param.BizAutoinsIdParam;
import vip.xiaonuo.equipment.modular.autoins.param.BizAutoinsPageParam;
import vip.xiaonuo.equipment.modular.autoins.service.BizAutoinsService;

import java.util.List;

/**
 * 流水号表Service接口实现类
 *
 * @author wsx
 * @date  2024/12/30 14:55
 **/
@Service
public class BizAutoinsServiceImpl extends ServiceImpl<BizAutoinsMapper, BizAutoins> implements BizAutoinsService {


    @Override
    public Page<BizAutoins> page(BizAutoinsPageParam equipmentAutoinsPageParam) {
        QueryWrapper<BizAutoins> queryWrapper = new QueryWrapper<BizAutoins>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(equipmentAutoinsPageParam.getSortField(), equipmentAutoinsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(equipmentAutoinsPageParam.getSortOrder());
            queryWrapper.orderBy(true, equipmentAutoinsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(equipmentAutoinsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizAutoins::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizAutoinsAddParam equipmentAutoinsAddParam) {
        BizAutoins equipmentAutoins = BeanUtil.toBean(equipmentAutoinsAddParam, BizAutoins.class);
        this.save(equipmentAutoins);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizAutoinsEditParam equipmentAutoinsEditParam) {
        BizAutoins equipmentAutoins = this.queryEntity(equipmentAutoinsEditParam.getId());
        BeanUtil.copyProperties(equipmentAutoinsEditParam, equipmentAutoins);
        this.updateById(equipmentAutoins);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizAutoinsIdParam> equipmentAutoinsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(equipmentAutoinsIdParamList, BizAutoinsIdParam::getId));
    }

    @Override
    public BizAutoins detail(BizAutoinsIdParam equipmentAutoinsIdParam) {
        return this.queryEntity(equipmentAutoinsIdParam.getId());
    }

    @Override
    public BizAutoins queryEntity(String id) {
        BizAutoins equipmentAutoins = this.getById(id);
        if(ObjectUtil.isEmpty(equipmentAutoins)) {
            throw new CommonException("流水号表不存在，id值为：{}", id);
        }
        return equipmentAutoins;
    }


    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public String getAutoIns(String insName) {
        return getAutoIns(insName,true);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public String getAutoIns(String insName,Boolean needDate){
        return this.getBaseMapper().getAutoIns(insName,needDate);
    }
}
