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
package vip.xiaonuo.biz.modular.certificateborrow.service.impl;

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
import vip.xiaonuo.biz.modular.certificateborrow.entity.BizCertificateBorrow;
import vip.xiaonuo.biz.modular.certificateborrow.mapper.BizCertificateBorrowMapper;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowAddParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowEditParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowIdParam;
import vip.xiaonuo.biz.modular.certificateborrow.param.BizCertificateBorrowPageParam;
import vip.xiaonuo.biz.modular.certificateborrow.service.BizCertificateBorrowService;

import java.util.List;

/**
 * 证书借用Service接口实现类
 *
 * @author yong
 * @date  2025/02/28 11:36
 **/
@Service
public class BizCertificateBorrowServiceImpl extends ServiceImpl<BizCertificateBorrowMapper, BizCertificateBorrow> implements BizCertificateBorrowService {


    @Override
    public Page<BizCertificateBorrow> page(BizCertificateBorrowPageParam bizCertificateBorrowPageParam) {
        QueryWrapper<BizCertificateBorrow> queryWrapper = new QueryWrapper<BizCertificateBorrow>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizCertificateBorrowPageParam.getCertificateId())) {
            queryWrapper.lambda().like(BizCertificateBorrow::getCertificateId, bizCertificateBorrowPageParam.getCertificateId());
        }
        if(ObjectUtil.isNotEmpty(bizCertificateBorrowPageParam.getBorrowId())) {
            queryWrapper.lambda().like(BizCertificateBorrow::getBorrowId, bizCertificateBorrowPageParam.getBorrowId());
        }

        if(ObjectUtil.isNotEmpty(bizCertificateBorrowPageParam.getCertificateName())) {
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM BIZ_CERTIFICATE C WHERE C.ID = BIZ_CERTIFICATE_BORROW.CERTIFICATE_ID AND C.CERTIFICATE_NAME LIKE '%"
                    + bizCertificateBorrowPageParam.getCertificateName().trim()+ "%' )"));

        }

        if(ObjectUtil.isNotEmpty(bizCertificateBorrowPageParam.getBorrowName())) {
            queryWrapper.and(i -> i.apply("EXISTS (SELECT 1 FROM SYS_USER U WHERE U.ID = BIZ_CERTIFICATE_BORROW.BORROW_ID AND U.NAME LIKE '%"
                    + bizCertificateBorrowPageParam.getBorrowName().trim()+ "%' )"));
        }

        if(ObjectUtil.isAllNotEmpty(bizCertificateBorrowPageParam.getSortField(), bizCertificateBorrowPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCertificateBorrowPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCertificateBorrowPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCertificateBorrowPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizCertificateBorrow::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCertificateBorrowAddParam bizCertificateBorrowAddParam) {
        BizCertificateBorrow bizCertificateBorrow = BeanUtil.toBean(bizCertificateBorrowAddParam, BizCertificateBorrow.class);
        this.save(bizCertificateBorrow);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCertificateBorrowEditParam bizCertificateBorrowEditParam) {
        BizCertificateBorrow bizCertificateBorrow = this.queryEntity(bizCertificateBorrowEditParam.getId());
        BeanUtil.copyProperties(bizCertificateBorrowEditParam, bizCertificateBorrow);
        this.updateById(bizCertificateBorrow);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCertificateBorrowIdParam> bizCertificateBorrowIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCertificateBorrowIdParamList, BizCertificateBorrowIdParam::getId));
    }

    @Override
    public BizCertificateBorrow detail(BizCertificateBorrowIdParam bizCertificateBorrowIdParam) {
        return this.queryEntity(bizCertificateBorrowIdParam.getId());
    }

    @Override
    public BizCertificateBorrow queryEntity(String id) {
        BizCertificateBorrow bizCertificateBorrow = this.getById(id);
        if(ObjectUtil.isEmpty(bizCertificateBorrow)) {
            throw new CommonException("证书借用不存在，id值为：{}", id);
        }
        return bizCertificateBorrow;
    }

}
