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
package vip.xiaonuo.qms.modular.qmscommonregistrationdetails.service.impl;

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
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity.QmsCommonRegistrationDetails;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.mapper.QmsCommonRegistrationDetailsMapper;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsAddParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsEditParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsIdParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.param.QmsCommonRegistrationDetailsPageParam;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.service.QmsCommonRegistrationDetailsService;

import java.util.List;

/**
 * qms检验登记明细表Service接口实现类
 *
 * @author zhangp
 * @date  2025/07/24 11:01
 **/
@Service
public class QmsCommonRegistrationDetailsServiceImpl extends ServiceImpl<QmsCommonRegistrationDetailsMapper, QmsCommonRegistrationDetails> implements QmsCommonRegistrationDetailsService {


    @Override
    public Page<QmsCommonRegistrationDetails> page(QmsCommonRegistrationDetailsPageParam qmsCommonRegistrationDetailsPageParam) {
        QueryWrapper<QmsCommonRegistrationDetails> queryWrapper = new QueryWrapper<QmsCommonRegistrationDetails>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(qmsCommonRegistrationDetailsPageParam.getCheckProject())) {
            queryWrapper.lambda().like(QmsCommonRegistrationDetails::getCheckProject, qmsCommonRegistrationDetailsPageParam.getCheckProject());
        }
        if(ObjectUtil.isAllNotEmpty(qmsCommonRegistrationDetailsPageParam.getSortField(), qmsCommonRegistrationDetailsPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsCommonRegistrationDetailsPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsCommonRegistrationDetailsPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsCommonRegistrationDetailsPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(QmsCommonRegistrationDetails::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsCommonRegistrationDetailsAddParam qmsCommonRegistrationDetailsAddParam) {
        QmsCommonRegistrationDetails qmsCommonRegistrationDetails = BeanUtil.toBean(qmsCommonRegistrationDetailsAddParam, QmsCommonRegistrationDetails.class);
        this.save(qmsCommonRegistrationDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(QmsCommonRegistrationDetailsEditParam qmsCommonRegistrationDetailsEditParam) {
        QmsCommonRegistrationDetails qmsCommonRegistrationDetails = this.queryEntity(qmsCommonRegistrationDetailsEditParam.getId());
        BeanUtil.copyProperties(qmsCommonRegistrationDetailsEditParam, qmsCommonRegistrationDetails);
        this.updateById(qmsCommonRegistrationDetails);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsCommonRegistrationDetailsIdParam> qmsCommonRegistrationDetailsIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsCommonRegistrationDetailsIdParamList, QmsCommonRegistrationDetailsIdParam::getId));
    }

    @Override
    public QmsCommonRegistrationDetails detail(QmsCommonRegistrationDetailsIdParam qmsCommonRegistrationDetailsIdParam) {
        return this.queryEntity(qmsCommonRegistrationDetailsIdParam.getId());
    }

    @Override
    public QmsCommonRegistrationDetails queryEntity(String id) {
        QmsCommonRegistrationDetails qmsCommonRegistrationDetails = this.getById(id);
        if(ObjectUtil.isEmpty(qmsCommonRegistrationDetails)) {
            throw new CommonException("qms检验登记明细表不存在，id值为：{}", id);
        }
        return qmsCommonRegistrationDetails;
    }

}
