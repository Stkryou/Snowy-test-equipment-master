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
package vip.xiaonuo.qms.modular.qmscommoniqcinspection.service.impl;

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
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.entity.QmsCommonIqcInspection;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.mapper.QmsCommonIqcInspectionMapper;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.param.QmsCommonIqcInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommoniqcinspection.service.QmsCommonIqcInspectionService;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.entity.QmsCommonIqcItem;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.service.QmsCommonIqcItemService;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity.QmsCommonRegistrationDetails;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsAddParam;

import java.util.Date;
import java.util.List;

/**
 * qms-IQC检验Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/25 09:35
 **/
@Service
public class QmsCommonIqcInspectionServiceImpl extends ServiceImpl<QmsCommonIqcInspectionMapper, QmsCommonIqcInspection> implements QmsCommonIqcInspectionService {

    @Autowired
    private QmsCommonIqcItemService itemService;

    @Override
    public Page<QmsCommonIqcInspection> page(QmsCommonIqcInspectionPageParam qmsCommonIqcInspectionPageParam) {
        QueryWrapper<QmsCommonIqcInspection> queryWrapper = new QueryWrapper<QmsCommonIqcInspection>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionPageParam.getPurchaseOrderNubmer())) {
            queryWrapper.lambda().like(QmsCommonIqcInspection::getPurchaseOrderNubmer, qmsCommonIqcInspectionPageParam.getPurchaseOrderNubmer());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionPageParam.getMaterialCode())) {
            queryWrapper.lambda().like(QmsCommonIqcInspection::getMaterialCode, qmsCommonIqcInspectionPageParam.getMaterialCode());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionPageParam.getMaterialName())) {
            queryWrapper.lambda().like(QmsCommonIqcInspection::getMaterialName, qmsCommonIqcInspectionPageParam.getMaterialName());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonIqcInspectionPageParam.getSortField(), qmsCommonIqcInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonIqcInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonIqcInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonIqcInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonIqcInspection::getId);
        }
        Page<QmsCommonIqcInspection> page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 遍历分页结果，查询每个检验单的明细
        page.getRecords().forEach(inspection -> {
            List<QmsCommonIqcItem> details = itemService.lambdaQuery()
                    .eq(QmsCommonIqcItem::getInspectionId, inspection.getId())
                    .list();
            inspection.setDetailsList(details);
        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonIqcInspectionAddParam qmsCommonIqcInspectionAddParam) {
        QmsCommonIqcInspection qmsCommonIqcInspection = BeanUtil.toBean(qmsCommonIqcInspectionAddParam, QmsCommonIqcInspection.class);
        this.save(qmsCommonIqcInspection);

        //更新明细
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionAddParam.getDetailsList())){
            List<QmsCommonIqcItemAddParam> items = qmsCommonIqcInspectionAddParam.getDetailsList();
            for(QmsCommonIqcItemAddParam item : items){
                item.setInspectionId(qmsCommonIqcInspection.getId());
                item.setRegistration(new Date());
                itemService.add(item);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonIqcInspectionEditParam qmsCommonIqcInspectionEditParam) {
        QmsCommonIqcInspection qmsCommonIqcInspection = this.queryEntity(qmsCommonIqcInspectionEditParam.getId());
        BeanUtil.copyProperties(qmsCommonIqcInspectionEditParam, qmsCommonIqcInspection);
        this.updateById(qmsCommonIqcInspection);

        //更新明细
        QueryWrapper<QmsCommonIqcItem> queryWrapper = new QueryWrapper<QmsCommonIqcItem>().checkSqlInjection();
        itemService.remove(queryWrapper.lambda().eq(QmsCommonIqcItem::getInspectionId, qmsCommonIqcInspection.getId()));
        if(ObjectUtil.isNotEmpty(qmsCommonIqcInspectionEditParam.getDetailsList())){
            List<QmsCommonIqcItemAddParam> items = qmsCommonIqcInspectionEditParam.getDetailsList();
            for(QmsCommonIqcItemAddParam item : items){
                item.setInspectionId(qmsCommonIqcInspection.getId());
                item.setRegistration(new Date());
                itemService.add(item);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonIqcInspectionIdParam> qmsCommonIqcInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonIqcInspectionIdParamList, QmsCommonIqcInspectionIdParam::getId));
    }

    @Override
    public QmsCommonIqcInspection detail(QmsCommonIqcInspectionIdParam qmsCommonIqcInspectionIdParam) {
        return this.queryEntity(qmsCommonIqcInspectionIdParam.getId());
    }

    @Override
    public QmsCommonIqcInspection queryEntity(String id) {
        QmsCommonIqcInspection qmsCommonIqcInspection = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonIqcInspection)) {
            throw new CommonException("qms-IQC检验不存在，id值为：{}", id);
        }
        return qmsCommonIqcInspection;
    }

}
