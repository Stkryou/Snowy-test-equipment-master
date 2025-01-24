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
package vip.xiaonuo.biz.modular.officesuppliesadd.service.impl;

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
import vip.xiaonuo.biz.modular.officesupplies.entity.BizOfficeSupplies;
import vip.xiaonuo.biz.modular.officesupplies.service.BizOfficeSuppliesService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.officesuppliesadd.entity.BizOfficeSuppliesAdd;
import vip.xiaonuo.biz.modular.officesuppliesadd.mapper.BizOfficeSuppliesAddMapper;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddAddParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddEditParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddIdParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddPageParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.service.BizOfficeSuppliesAddService;

import java.util.List;

/**
 * 办公用品入库Service接口实现类
 *
 * @author wsx
 * @date  2025/01/23 11:43
 **/
@Service
public class BizOfficeSuppliesAddServiceImpl extends ServiceImpl<BizOfficeSuppliesAddMapper, BizOfficeSuppliesAdd> implements BizOfficeSuppliesAddService {

    @Resource
    private BizOfficeSuppliesService bizOfficeSuppliesService;

    @Override
    public Page<BizOfficeSuppliesAdd> page(BizOfficeSuppliesAddPageParam bizOfficeSuppliesAddPageParam) {
        QueryWrapper<BizOfficeSuppliesAdd> queryWrapper = new QueryWrapper<BizOfficeSuppliesAdd>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizOfficeSuppliesAddPageParam.getSortField(), bizOfficeSuppliesAddPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizOfficeSuppliesAddPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizOfficeSuppliesAddPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizOfficeSuppliesAddPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizOfficeSuppliesAdd::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizOfficeSuppliesAddAddParam bizOfficeSuppliesAddAddParam) {
        BizOfficeSupplies bizOfficeSupplies = bizOfficeSuppliesService.queryEntity(bizOfficeSuppliesAddAddParam.getOfficeSuppliesId());
        BizOfficeSuppliesAdd bizOfficeSuppliesAdd = BeanUtil.toBean(bizOfficeSuppliesAddAddParam, BizOfficeSuppliesAdd.class);
        bizOfficeSuppliesAdd.setUnit(bizOfficeSupplies.getSuppliesUnit());
        this.save(bizOfficeSuppliesAdd);
        bizOfficeSuppliesService.operateStock(bizOfficeSuppliesAddAddParam.getOfficeSuppliesId(), 1, bizOfficeSuppliesAddAddParam.getAddNum());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizOfficeSuppliesAddEditParam bizOfficeSuppliesAddEditParam) {
        BizOfficeSuppliesAdd bizOfficeSuppliesAdd = this.queryEntity(bizOfficeSuppliesAddEditParam.getId());
        BeanUtil.copyProperties(bizOfficeSuppliesAddEditParam, bizOfficeSuppliesAdd);
        this.updateById(bizOfficeSuppliesAdd);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizOfficeSuppliesAddIdParam> bizOfficeSuppliesAddIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizOfficeSuppliesAddIdParamList, BizOfficeSuppliesAddIdParam::getId));
    }

    @Override
    public BizOfficeSuppliesAdd detail(BizOfficeSuppliesAddIdParam bizOfficeSuppliesAddIdParam) {
        return this.queryEntity(bizOfficeSuppliesAddIdParam.getId());
    }

    @Override
    public BizOfficeSuppliesAdd queryEntity(String id) {
        BizOfficeSuppliesAdd bizOfficeSuppliesAdd = this.getById(id);
        if(ObjectUtil.isEmpty(bizOfficeSuppliesAdd)) {
            throw new CommonException("办公用品入库不存在，id值为：{}", id);
        }
        return bizOfficeSuppliesAdd;
    }

}
