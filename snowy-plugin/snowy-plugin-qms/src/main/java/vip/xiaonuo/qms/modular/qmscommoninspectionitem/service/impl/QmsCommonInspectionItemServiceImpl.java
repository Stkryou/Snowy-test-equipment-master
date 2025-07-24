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
package vip.xiaonuo.qms.modular.qmscommoninspectionitem.service.impl;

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
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.entity.QmsCommonInspectionItem;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.mapper.QmsCommonInspectionItemMapper;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemEditParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemIdParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemPageParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.service.QmsCommonInspectionItemService;

import java.util.List;

/**
 * qms检验项目Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/24 10:59
 **/
@Service
public class QmsCommonInspectionItemServiceImpl extends ServiceImpl<QmsCommonInspectionItemMapper, QmsCommonInspectionItem> implements QmsCommonInspectionItemService {


    @Override
    public Page<QmsCommonInspectionItem> page(QmsCommonInspectionItemPageParam qmsCommonInspectionItemPageParam) {
        QueryWrapper<QmsCommonInspectionItem> queryWrapper = new QueryWrapper<QmsCommonInspectionItem>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonInspectionItemPageParam.getCheckProject())) {
            queryWrapper.lambda().like(QmsCommonInspectionItem::getCheckProject, qmsCommonInspectionItemPageParam.getCheckProject());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonInspectionItemPageParam.getSortField(), qmsCommonInspectionItemPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonInspectionItemPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonInspectionItemPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonInspectionItemPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonInspectionItem::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonInspectionItemAddParam qmsCommonInspectionItemAddParam) {
        QmsCommonInspectionItem qmsCommonInspectionItem = BeanUtil.toBean(qmsCommonInspectionItemAddParam, QmsCommonInspectionItem.class);
        this.save(qmsCommonInspectionItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonInspectionItemEditParam qmsCommonInspectionItemEditParam) {
        QmsCommonInspectionItem qmsCommonInspectionItem = this.queryEntity(qmsCommonInspectionItemEditParam.getId());
        BeanUtil.copyProperties(qmsCommonInspectionItemEditParam, qmsCommonInspectionItem);
        this.updateById(qmsCommonInspectionItem);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonInspectionItemIdParam> qmsCommonInspectionItemIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonInspectionItemIdParamList, QmsCommonInspectionItemIdParam::getId));
    }

    @Override
    public QmsCommonInspectionItem detail(QmsCommonInspectionItemIdParam qmsCommonInspectionItemIdParam) {
        return this.queryEntity(qmsCommonInspectionItemIdParam.getId());
    }

    @Override
    public QmsCommonInspectionItem queryEntity(String id) {
        QmsCommonInspectionItem qmsCommonInspectionItem = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonInspectionItem)) {
            throw new CommonException("qms检验项目不存在，id值为：{}", id);
        }
        return qmsCommonInspectionItem;
    }

}
