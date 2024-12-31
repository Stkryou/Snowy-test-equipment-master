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
package vip.xiaonuo.flw.modular.seal.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.lang.tree.Tree;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.flw.modular.seal.entity.FlwSeal;
import vip.xiaonuo.flw.modular.seal.enums.FlwSealIsDefaultEnum;
import vip.xiaonuo.flw.modular.seal.mapper.FlwSealMapper;
import vip.xiaonuo.flw.modular.seal.param.FlwSealAddParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealEditParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealIdParam;
import vip.xiaonuo.flw.modular.seal.param.FlwSealPageParam;
import vip.xiaonuo.flw.modular.seal.service.FlwSealService;
import vip.xiaonuo.sys.api.SysOrgApi;

import java.util.List;

/**
 * 印章管理Service接口实现类
 *
 * @author yubaoshan
 * @date  2024/08/04 23:24
 **/
@Service
public class FlwSealServiceImpl extends ServiceImpl<FlwSealMapper, FlwSeal> implements FlwSealService {

    @Resource
    private SysOrgApi sysOrgApi;

    @Override
    public Page<FlwSeal> page(FlwSealPageParam flwSealPageParam) {
        QueryWrapper<FlwSeal> queryWrapper = new QueryWrapper<FlwSeal>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(flwSealPageParam.getTitle())) {
            queryWrapper.lambda().like(FlwSeal::getTitle, flwSealPageParam.getTitle());
        }
        if(ObjectUtil.isNotEmpty(flwSealPageParam.getOrgId())) {
            queryWrapper.lambda().eq(FlwSeal::getOrgId, flwSealPageParam.getOrgId());
        }
        queryWrapper.lambda().orderByAsc(FlwSeal::getCreateTime);
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(FlwSealAddParam flwSealAddParam) {
        FlwSeal flwSeal = BeanUtil.toBean(flwSealAddParam, FlwSeal.class);
        // 查询是否有默认的，如果没有，就设为默认
        long defaultCount = this.count(new LambdaQueryWrapper<FlwSeal>()
                .eq(FlwSeal::getIsDefault, FlwSealIsDefaultEnum.YES.getValue()));
        flwSeal.setIsDefault(FlwSealIsDefaultEnum.YES.getValue());
        if (defaultCount > 0) {
            flwSeal.setIsDefault(FlwSealIsDefaultEnum.NO.getValue());
        }
        this.save(flwSeal);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(FlwSealEditParam flwSealEditParam) {
        FlwSeal flwSeal = this.queryEntity(flwSealEditParam.getId());
        BeanUtil.copyProperties(flwSealEditParam, flwSeal);
        this.updateById(flwSeal);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<FlwSealIdParam> flwSealIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(flwSealIdParamList, FlwSealIdParam::getId));
    }

    @Override
    public FlwSeal detail(FlwSealIdParam flwSealIdParam) {
        return this.queryEntity(flwSealIdParam.getId());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void setAsDefault(FlwSealIdParam flwSealIdParam) {
        FlwSeal flwSeal = this.queryEntity(flwSealIdParam.getId());
        // 将已有的设为非默认
        this.update(new LambdaUpdateWrapper<FlwSeal>()
                .eq(FlwSeal::getIsDefault,FlwSealIsDefaultEnum.YES.getValue())
                .set(FlwSeal::getIsDefault, FlwSealIsDefaultEnum.NO.getValue()));
        // 将其设为默认的
        flwSeal.setIsDefault(FlwSealIsDefaultEnum.YES.getValue());
        this.updateById(flwSeal);
    }

    @Override
    public FlwSeal queryEntity(String id) {
        FlwSeal flwSeal = this.getById(id);
        if(ObjectUtil.isEmpty(flwSeal)) {
            throw new CommonException("印章不存在，id值为：{}", id);
        }
        return flwSeal;
    }

    @Override
    public List<Tree<String>> orgTreeSelector() {
        return sysOrgApi.orgTreeSelector();
    }
}
