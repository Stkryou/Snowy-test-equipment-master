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
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.car.service.BizCarService;
import vip.xiaonuo.biz.modular.relation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.BizRelationService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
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
import vip.xiaonuo.dev.api.DevFileApi;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 用车登记Service接口实现类
 *
 * @author yjy
 * @date  2025/01/21 15:49
 **/
@Service
public class BizRegistrationCarServiceImpl extends ServiceImpl<BizRegistrationCarMapper, BizRegistrationCar> implements BizRegistrationCarService {

    @Resource
    private BizRelationService bizRelationService;


    @Resource
    private BizCarService bizCarService;

    @Resource
    private BizUserService bizUserService;

    @Resource
    private DevFileApi devFileApi;

    @Override
    public Page<BizRegistrationCar> page(BizRegistrationCarPageParam bizRegistrationCarPageParam) {
        QueryWrapper<BizRegistrationCar> queryWrapper = new QueryWrapper<BizRegistrationCar>().checkSqlInjection();
        if (ObjectUtil.isNotEmpty(bizRegistrationCarPageParam.getSearchKey())) {
            String searchKey = "%" + bizRegistrationCarPageParam.getSearchKey() + "%";
            queryWrapper.and(wrapper ->
                    wrapper
                            // 关联 BIZ_CAR 表
                            .apply("EXISTS (SELECT 1 FROM BIZ_CAR WHERE BIZ_REGISTRATION_CAR.CAR_ID = BIZ_CAR.ID AND BIZ_CAR.CAR_NAME LIKE {0})", searchKey)
                            .or()
                            // 关联 SYS_USER 表
                            .apply("EXISTS (SELECT 1 FROM SYS_USER WHERE SYS_USER.ID = BIZ_REGISTRATION_CAR.CAR_USE_ID AND SYS_USER.NAME LIKE {0})", searchKey)
            );
        }
        //注释，查看用车记录
//        queryWrapper.lambda().eq(BizRegistrationCar::getIfEnd,0);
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
        BizCar bizCar = bizCarService.queryEntity(bizRegistrationCarAddParam.getCarId());
        if (bizCar.getCarStatus() == 0){
            throw new CommonException("车辆未启用");
        }
        switch (bizCar.getCarUseStatus()) {
            case 1 -> throw new CommonException("车辆正在使用");
            case 2 -> throw new CommonException("车辆正在维修");
            case 3 -> throw new CommonException("车辆已报废");
        }
        BizRegistrationCar bizRegistrationCar = BeanUtil.toBean(bizRegistrationCarAddParam, BizRegistrationCar.class);
        bizRegistrationCar.setIfEnd(false);
        this.save(bizRegistrationCar);

        bizCar.setCarUseStatus(1);
        bizCarService.updateById(bizCar);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizRegistrationCarEditParam bizRegistrationCarEditParam) {
        BizRegistrationCar bizRegistrationCar = this.queryEntity(bizRegistrationCarEditParam.getId());
        BeanUtil.copyProperties(bizRegistrationCarEditParam, bizRegistrationCar);
        bizRegistrationCar.setIfEnd(true);
        this.updateById(bizRegistrationCar);
//        if (CollUtil.isNotEmpty(bizRegistrationCarEditParam.getCarAnnex())){
//            bizRelationService.saveRelationBatchWithClear(bizRegistrationCar.getId(),bizRegistrationCarEditParam.getCarAnnex(), BizRelationCategoryEnum.BIZ_CAR_REGISTER_FILE.getValue());
//        }
        BizCar bizCar = bizCarService.queryEntity(bizRegistrationCar.getCarId());
        bizCar.setCarUseStatus(0);
        bizCarService.updateById(bizCar);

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
