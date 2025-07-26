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
package vip.xiaonuo.qms.modular.qmscommondefetiveitem.service.impl;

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
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.entity.QmsCommonDefetiveItem;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.mapper.QmsCommonDefetiveItemMapper;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemAddParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemEditParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemIdParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemPageParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.service.QmsCommonDefetiveItemService;

import java.util.List;

/**
 * qms首末检不良明细表Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/24 10:57
 **/
@Service
public class QmsCommonDefetiveItemServiceImpl extends ServiceImpl<QmsCommonDefetiveItemMapper, QmsCommonDefetiveItem> implements QmsCommonDefetiveItemService {


    @Override
    public Page<QmsCommonDefetiveItem> page(QmsCommonDefetiveItemPageParam qmsCommonDefetiveItemPageParam) {
        QueryWrapper<QmsCommonDefetiveItem> queryWrapper = new QueryWrapper<QmsCommonDefetiveItem>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonDefetiveItemPageParam.getBillCode())) {
            queryWrapper.lambda().like(QmsCommonDefetiveItem::getBillCode, qmsCommonDefetiveItemPageParam.getBillCode());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonDefetiveItemPageParam.getSortField(), qmsCommonDefetiveItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonDefetiveItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonDefetiveItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonDefetiveItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonDefetiveItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonDefetiveItemAddParam qmsCommonDefetiveItemAddParam) {
        QmsCommonDefetiveItem qmsCommonDefetiveItem = BeanUtil.toBean(qmsCommonDefetiveItemAddParam, QmsCommonDefetiveItem.class);
        this.save(qmsCommonDefetiveItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonDefetiveItemEditParam qmsCommonDefetiveItemEditParam) {
        QmsCommonDefetiveItem qmsCommonDefetiveItem = this.queryEntity(qmsCommonDefetiveItemEditParam.getId());
        BeanUtil.copyProperties(qmsCommonDefetiveItemEditParam, qmsCommonDefetiveItem);
        this.updateById(qmsCommonDefetiveItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonDefetiveItemIdParam> qmsCommonDefetiveItemIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonDefetiveItemIdParamList, QmsCommonDefetiveItemIdParam::getId));
    }

    @Override
    public QmsCommonDefetiveItem detail(QmsCommonDefetiveItemIdParam qmsCommonDefetiveItemIdParam) {
        return this.queryEntity(qmsCommonDefetiveItemIdParam.getId());
    }

    @Override
    public QmsCommonDefetiveItem queryEntity(String id) {
        QmsCommonDefetiveItem qmsCommonDefetiveItem = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonDefetiveItem)) {
            throw new CommonException("qms首末检不良明细表不存在，id值为：{}", id);
        }
        return qmsCommonDefetiveItem;
    }

}
