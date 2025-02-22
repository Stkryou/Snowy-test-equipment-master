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
package vip.xiaonuo.biz.modular.car.service.impl;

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
import vip.xiaonuo.biz.modular.addressbook.entity.BizAddressBook;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.car.mapper.BizCarMapper;
import vip.xiaonuo.biz.modular.car.param.BizCarAddParam;
import vip.xiaonuo.biz.modular.car.param.BizCarEditParam;
import vip.xiaonuo.biz.modular.car.param.BizCarIdParam;
import vip.xiaonuo.biz.modular.car.param.BizCarPageParam;
import vip.xiaonuo.biz.modular.car.service.BizCarService;

import java.util.List;

/**
 * 车辆信息 Service接口实现类
 *
 * @author yjy
 * @date  2025/01/21 12:15
 **/
@Service
public class BizCarServiceImpl extends ServiceImpl<BizCarMapper, BizCar> implements BizCarService {

    @Resource
    private BizOAFileService bizOAFileService;

    @Override
    public Page<BizCar> page(BizCarPageParam bizCarPageParam) {
        QueryWrapper<BizCar> queryWrapper = new QueryWrapper<BizCar>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCarPageParam.getCarName())) {
            queryWrapper.lambda().like(BizCar::getCarName, bizCarPageParam.getCarName());
        }
        if(ObjectUtil.isNotEmpty(bizCarPageParam.getCarType())) {
            queryWrapper.lambda().like(BizCar::getCarType, bizCarPageParam.getCarType());
        }
        if(ObjectUtil.isNotEmpty(bizCarPageParam.getCarLicensePlate())) {
            queryWrapper.lambda().like(BizCar::getCarLicensePlate, bizCarPageParam.getCarLicensePlate());
        }
        if(ObjectUtil.isAllNotEmpty(bizCarPageParam.getSortField(), bizCarPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCarPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCarPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCarPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCar::getId);
        }
        if(ObjectUtil.isNotEmpty(bizCarPageParam.getSearchKey())){
            queryWrapper.lambda().like(BizCar::getCarModelNumber, bizCarPageParam.getSearchKey()).or()
                    .like(BizCar::getCarName, bizCarPageParam.getSearchKey()).or().like(BizCar::getCarType,bizCarPageParam.getSearchKey());
        }

        Page<BizCar> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);
        page.getRecords().forEach(bizCar -> {
            List<BizOAFile> fileList = bizOAFileService.listByParentId(bizCar.getId());
            if (CollUtil.isNotEmpty(fileList)){
                bizCar.setCarAnnex(fileList);
            }
        });
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCarAddParam bizCarAddParam) {
        BizCar bizCar = BeanUtil.toBean(bizCarAddParam, BizCar.class);
        this.save(bizCar);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCarEditParam bizCarEditParam) {
        BizCar bizCar = this.queryEntity(bizCarEditParam.getId());
        BeanUtil.copyProperties(bizCarEditParam, bizCar);
        this.updateById(bizCar);
        if (ObjectUtil.isNotEmpty(bizCarEditParam.getCarAnnex())){
            bizOAFileService.removeByParentId(bizCar.getId());
            for (BizOAFile carAnnex : bizCarEditParam.getCarAnnex()) {
                carAnnex.setParentId(bizCar.getId());
                carAnnex.setId(null);
            }
            bizOAFileService.saveBatch(bizCarEditParam.getCarAnnex());
        }else {
            bizOAFileService.removeByParentId(bizCar.getId());
        }

    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCarIdParam> bizCarIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCarIdParamList, BizCarIdParam::getId));
    }

    @Override
    public BizCar detail(BizCarIdParam bizCarIdParam) {
        BizCar bizCar = this.queryEntity(bizCarIdParam.getId());
        bizCar.setCarAnnex(bizOAFileService.listByParentId(bizCar.getId()));
        return bizCar;
    }

    @Override
    public BizCar queryEntity(String id) {
        BizCar bizCar = this.getById(id);
        if(ObjectUtil.isEmpty(bizCar)) {
            throw new CommonException("车辆信息 不存在，id值为：{}", id);
        }
        return bizCar;
    }

    @Override
    public List<BizCar> validList() {
        return this.list(new QueryWrapper<BizCar>().lambda().eq(BizCar::getCarStatus,1).eq(BizCar::getCarUseStatus,0));
    }
}
