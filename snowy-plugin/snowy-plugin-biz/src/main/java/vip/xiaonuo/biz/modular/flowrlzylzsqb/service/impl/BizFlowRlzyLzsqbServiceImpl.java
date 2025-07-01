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
package vip.xiaonuo.biz.modular.flowrlzylzsqb.service.impl;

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
import vip.xiaonuo.biz.modular.flowrlzylzsqb.entity.BizFlowRlzyLzsqb;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.mapper.BizFlowRlzyLzsqbMapper;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.BizFlowRlzyLzsqbAddParam;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.BizFlowRlzyLzsqbEditParam;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.BizFlowRlzyLzsqbIdParam;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.BizFlowRlzyLzsqbPageParam;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.service.BizFlowRlzyLzsqbService;

import java.util.List;

/**
 * 工作流-人力资源-离职申请表Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/24 11:30
 **/
@Service
public class BizFlowRlzyLzsqbServiceImpl extends ServiceImpl<BizFlowRlzyLzsqbMapper, BizFlowRlzyLzsqb> implements BizFlowRlzyLzsqbService {


    @Override
    public Page<BizFlowRlzyLzsqb> page(BizFlowRlzyLzsqbPageParam bizFlowRlzyLzsqbPageParam) {
        QueryWrapper<BizFlowRlzyLzsqb> queryWrapper = new QueryWrapper<BizFlowRlzyLzsqb>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizFlowRlzyLzsqbPageParam.getXm())){
            queryWrapper.lambda().like(BizFlowRlzyLzsqb::getXm, bizFlowRlzyLzsqbPageParam.getXm());
        }
        if(ObjectUtil.isNotEmpty(bizFlowRlzyLzsqbPageParam.getGz())) {
            queryWrapper.lambda().like(BizFlowRlzyLzsqb::getGz, bizFlowRlzyLzsqbPageParam.getGz());
        }
        if(ObjectUtil.isAllNotEmpty(bizFlowRlzyLzsqbPageParam.getSortField(), bizFlowRlzyLzsqbPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFlowRlzyLzsqbPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFlowRlzyLzsqbPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFlowRlzyLzsqbPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFlowRlzyLzsqb::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFlowRlzyLzsqbAddParam bizFlowRlzyLzsqbAddParam) {
        BizFlowRlzyLzsqb bizFlowRlzyLzsqb = BeanUtil.toBean(bizFlowRlzyLzsqbAddParam, BizFlowRlzyLzsqb.class);
        this.save(bizFlowRlzyLzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFlowRlzyLzsqbEditParam bizFlowRlzyLzsqbEditParam) {
        BizFlowRlzyLzsqb bizFlowRlzyLzsqb = this.queryEntity(bizFlowRlzyLzsqbEditParam.getId());
        BeanUtil.copyProperties(bizFlowRlzyLzsqbEditParam, bizFlowRlzyLzsqb);
        this.updateById(bizFlowRlzyLzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFlowRlzyLzsqbIdParam> bizFlowRlzyLzsqbIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFlowRlzyLzsqbIdParamList, BizFlowRlzyLzsqbIdParam::getId));
    }

    @Override
    public BizFlowRlzyLzsqb detail(BizFlowRlzyLzsqbIdParam bizFlowRlzyLzsqbIdParam) {
        return this.queryEntity(bizFlowRlzyLzsqbIdParam.getId());
    }

    @Override
    public BizFlowRlzyLzsqb queryEntity(String id) {
        BizFlowRlzyLzsqb bizFlowRlzyLzsqb = this.getById(id);
        if(ObjectUtil.isEmpty(bizFlowRlzyLzsqb)) {
            throw new CommonException("工作流-人力资源-离职申请表不存在，id值为：{}", id);
        }
        return bizFlowRlzyLzsqb;
    }

}
