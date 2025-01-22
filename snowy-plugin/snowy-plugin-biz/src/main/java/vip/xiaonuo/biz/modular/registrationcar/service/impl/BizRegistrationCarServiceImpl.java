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
package vip.xiaonuo.biz.modular.registrationcar.service.impl;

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
import vip.xiaonuo.biz.modular.registrationcar.entity.BizRegistrationCar;
import vip.xiaonuo.biz.modular.registrationcar.mapper.BizRegistrationCarMapper;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarAddParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarEditParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarIdParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarPageParam;
import vip.xiaonuo.biz.modular.registrationcar.service.BizRegistrationCarService;

import java.util.List;

/**
 * 用车登记Service接口实现类
 *
 * @author yjy
 * @date  2025/01/21 15:49
 **/
@Service
public class BizRegistrationCarServiceImpl extends ServiceImpl<BizRegistrationCarMapper, BizRegistrationCar> implements BizRegistrationCarService {


    @Override
    public Page<BizRegistrationCar> page(BizRegistrationCarPageParam bizRegistrationCarPageParam) {
        QueryWrapper<BizRegistrationCar> queryWrapper = new QueryWrapper<BizRegistrationCar>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizRegistrationCarPageParam.getCarUseName())) {
            queryWrapper.lambda().like(BizRegistrationCar::getCarUseName, bizRegistrationCarPageParam.getCarUseName());
        }
        if(ObjectUtil.isAllNotEmpty(bizRegistrationCarPageParam.getSortField(), bizRegistrationCarPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizRegistrationCarPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizRegistrationCarPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizRegistrationCarPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizRegistrationCar::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizRegistrationCarAddParam bizRegistrationCarAddParam) {
        BizRegistrationCar bizRegistrationCar = BeanUtil.toBean(bizRegistrationCarAddParam, BizRegistrationCar.class);
        this.save(bizRegistrationCar);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizRegistrationCarEditParam bizRegistrationCarEditParam) {
        BizRegistrationCar bizRegistrationCar = this.queryEntity(bizRegistrationCarEditParam.getId());
        BeanUtil.copyProperties(bizRegistrationCarEditParam, bizRegistrationCar);
        this.updateById(bizRegistrationCar);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizRegistrationCarIdParam> bizRegistrationCarIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizRegistrationCarIdParamList, BizRegistrationCarIdParam::getId));
    }

    @Override
    public BizRegistrationCar detail(BizRegistrationCarIdParam bizRegistrationCarIdParam) {
        return this.queryEntity(bizRegistrationCarIdParam.getId());
    }

    @Override
    public BizRegistrationCar queryEntity(String id) {
        BizRegistrationCar bizRegistrationCar = this.getById(id);
        if(ObjectUtil.isEmpty(bizRegistrationCar)) {
            throw new CommonException("用车登记不存在，id值为：{}", id);
        }
        return bizRegistrationCar;
    }

}
