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
package vip.xiaonuo.qms.modular.qmscommonprocessinspection.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.entity.QmsCommonDefetiveItem;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.entity.QmsCommonInspectionItem;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.service.QmsCommonInspectionItemService;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.entity.QmsCommonProcessInspection;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.mapper.QmsCommonProcessInspectionMapper;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.service.QmsCommonProcessInspectionService;

import java.util.List;

/**
 * qms过程巡检Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/24 10:58
 **/
@Service
public class QmsCommonProcessInspectionServiceImpl extends ServiceImpl<QmsCommonProcessInspectionMapper, QmsCommonProcessInspection> implements QmsCommonProcessInspectionService {

    @Autowired
    private QmsCommonInspectionItemService itemService;

    @Override
    public Page<QmsCommonProcessInspection> page(QmsCommonProcessInspectionPageParam qmsCommonProcessInspectionPageParam) {
        QueryWrapper<QmsCommonProcessInspection> queryWrapper = new QueryWrapper<QmsCommonProcessInspection>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonProcessInspectionPageParam.getProductTask())) {
            queryWrapper.lambda().like(QmsCommonProcessInspection::getProductTask, qmsCommonProcessInspectionPageParam.getProductTask());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonProcessInspectionPageParam.getProductNubmer())) {
            queryWrapper.lambda().like(QmsCommonProcessInspection::getProductNubmer, qmsCommonProcessInspectionPageParam.getProductNubmer());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonProcessInspectionPageParam.getSortField(), qmsCommonProcessInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonProcessInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonProcessInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonProcessInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonProcessInspection::getId);
        }
        Page<QmsCommonProcessInspection>  page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 遍历分页结果，查询每个检验单的明细
        page.getRecords().forEach(inspection -> {
            List<QmsCommonInspectionItem> items = itemService.lambdaQuery()
                    .eq(QmsCommonInspectionItem::getInspectionId, inspection.getId())
                    .list();
            inspection.setDetailsList(items);
        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonProcessInspectionAddParam qmsCommonProcessInspectionAddParam) {
        QmsCommonProcessInspection qmsCommonProcessInspection = BeanUtil.toBean(qmsCommonProcessInspectionAddParam, QmsCommonProcessInspection.class);
        this.save(qmsCommonProcessInspection);

        //更新明细
        if(ObjectUtil.isNotEmpty(qmsCommonProcessInspectionAddParam.getDetailsList())){
            List<QmsCommonInspectionItemAddParam> items = qmsCommonProcessInspectionAddParam.getDetailsList();
            for(QmsCommonInspectionItemAddParam item : items){
                item.setInspectionId(qmsCommonProcessInspection.getId());
                itemService.add(item);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonProcessInspectionEditParam qmsCommonProcessInspectionEditParam) {
        QmsCommonProcessInspection qmsCommonProcessInspection = this.queryEntity(qmsCommonProcessInspectionEditParam.getId());
        BeanUtil.copyProperties(qmsCommonProcessInspectionEditParam, qmsCommonProcessInspection);
        this.updateById(qmsCommonProcessInspection);

        //更新明细
        QueryWrapper<QmsCommonInspectionItem> queryWrapper = new QueryWrapper<QmsCommonInspectionItem>().checkSqlInjection();
        itemService.remove(queryWrapper.lambda().eq(QmsCommonInspectionItem::getInspectionId, qmsCommonProcessInspection.getId()));
        if(ObjectUtil.isNotEmpty(qmsCommonProcessInspectionEditParam.getDetailsList())){
            List<QmsCommonInspectionItemAddParam> items = qmsCommonProcessInspectionEditParam.getDetailsList();
            for(QmsCommonInspectionItemAddParam item : items){
                item.setInspectionId(qmsCommonProcessInspection.getId());
                itemService.add(item);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonProcessInspectionIdParam> qmsCommonProcessInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonProcessInspectionIdParamList, QmsCommonProcessInspectionIdParam::getId));
    }

    @Override
    public QmsCommonProcessInspection detail(QmsCommonProcessInspectionIdParam qmsCommonProcessInspectionIdParam) {
        return this.queryEntity(qmsCommonProcessInspectionIdParam.getId());
    }

    @Override
    public QmsCommonProcessInspection queryEntity(String id) {
        QmsCommonProcessInspection qmsCommonProcessInspection = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonProcessInspection)) {
            throw new CommonException("qms过程巡检不存在，id值为：{}", id);
        }
        return qmsCommonProcessInspection;
    }

}
