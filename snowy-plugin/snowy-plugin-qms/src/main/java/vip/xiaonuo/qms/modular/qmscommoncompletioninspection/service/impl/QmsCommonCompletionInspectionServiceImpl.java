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
package vip.xiaonuo.qms.modular.qmscommoncompletioninspection.service.impl;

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
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.entity.QmsCommonCompletionInspection;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.mapper.QmsCommonCompletionInspectionMapper;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.param.QmsCommonCompletionInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommoncompletioninspection.service.QmsCommonCompletionInspectionService;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity.QmsCommonRegistrationDetails;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsAddParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.service.QmsCommonRegistrationDetailsService;

import java.util.List;

/**
 * qms完工检验表Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/24 11:00
 **/
@Service
public class QmsCommonCompletionInspectionServiceImpl extends ServiceImpl<QmsCommonCompletionInspectionMapper, QmsCommonCompletionInspection> implements QmsCommonCompletionInspectionService {

    @Autowired
    private QmsCommonRegistrationDetailsService detailsService;

    @Override
    public Page<QmsCommonCompletionInspection> page(QmsCommonCompletionInspectionPageParam qmsCommonCompletionInspectionPageParam) {
        QueryWrapper<QmsCommonCompletionInspection> queryWrapper = new QueryWrapper<QmsCommonCompletionInspection>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonCompletionInspectionPageParam.getProductTask())) {
            queryWrapper.lambda().like(QmsCommonCompletionInspection::getProductTask, qmsCommonCompletionInspectionPageParam.getProductTask());
        }
        if(ObjectUtil.isNotEmpty(qmsCommonCompletionInspectionPageParam.getProductNumber())) {
            queryWrapper.lambda().like(QmsCommonCompletionInspection::getProductNumber, qmsCommonCompletionInspectionPageParam.getProductNumber());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonCompletionInspectionPageParam.getSortField(), qmsCommonCompletionInspectionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonCompletionInspectionPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonCompletionInspectionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonCompletionInspectionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonCompletionInspection::getId);
        }
        Page<QmsCommonCompletionInspection>  page = this.page(CommonPageRequest.defaultPage(), queryWrapper);

        // 遍历分页结果，查询每个检验单的明细
        page.getRecords().forEach(inspection -> {
            List<QmsCommonRegistrationDetails> details = detailsService.lambdaQuery()
                    .eq(QmsCommonRegistrationDetails::getInspectionId, inspection.getId())
                    .list();
            inspection.setDetailsList(details);
        });

        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonCompletionInspectionAddParam qmsCommonCompletionInspectionAddParam) {
        QmsCommonCompletionInspection qmsCommonCompletionInspection = BeanUtil.toBean(qmsCommonCompletionInspectionAddParam, QmsCommonCompletionInspection.class);
        this.save(qmsCommonCompletionInspection);

        //更新明细
        if(ObjectUtil.isNotEmpty(qmsCommonCompletionInspectionAddParam.getDetailsList())){
            List<QmsCommonRegistrationDetailsAddParam> details = qmsCommonCompletionInspectionAddParam.getDetailsList();
            for(QmsCommonRegistrationDetailsAddParam detail : details){
                detail.setInspectionId(qmsCommonCompletionInspection.getId());
                detailsService.add(detail);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonCompletionInspectionEditParam qmsCommonCompletionInspectionEditParam) {
        QmsCommonCompletionInspection qmsCommonCompletionInspection = this.queryEntity(qmsCommonCompletionInspectionEditParam.getId());
        BeanUtil.copyProperties(qmsCommonCompletionInspectionEditParam, qmsCommonCompletionInspection);
        this.updateById(qmsCommonCompletionInspection);

        //更新明细
        QueryWrapper<QmsCommonRegistrationDetails> queryWrapper = new QueryWrapper<QmsCommonRegistrationDetails>().checkSqlInjection();
        detailsService.remove(queryWrapper.lambda().eq(QmsCommonRegistrationDetails::getInspectionId, qmsCommonCompletionInspectionEditParam.getId()));
        if(ObjectUtil.isNotEmpty(qmsCommonCompletionInspectionEditParam.getDetailsList())){
            List<QmsCommonRegistrationDetailsAddParam> details = qmsCommonCompletionInspectionEditParam.getDetailsList();
            for(QmsCommonRegistrationDetailsAddParam detail : details){
                detail.setInspectionId(qmsCommonCompletionInspection.getId());
                detailsService.add(detail);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonCompletionInspectionIdParam> qmsCommonCompletionInspectionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonCompletionInspectionIdParamList, QmsCommonCompletionInspectionIdParam::getId));
    }

    @Override
    public QmsCommonCompletionInspection detail(QmsCommonCompletionInspectionIdParam qmsCommonCompletionInspectionIdParam) {
        return this.queryEntity(qmsCommonCompletionInspectionIdParam.getId());
    }

    @Override
    public QmsCommonCompletionInspection queryEntity(String id) {
        QmsCommonCompletionInspection qmsCommonCompletionInspection = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonCompletionInspection)) {
            throw new CommonException("qms完工检验表不存在，id值为：{}", id);
        }
        return qmsCommonCompletionInspection;
    }

}
