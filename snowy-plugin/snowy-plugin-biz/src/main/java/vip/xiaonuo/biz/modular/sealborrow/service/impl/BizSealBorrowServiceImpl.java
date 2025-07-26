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
package vip.xiaonuo.biz.modular.sealborrow.service.impl;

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
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.biz.modular.seal.service.BizSealService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.sealborrow.entity.BizSealBorrow;
import vip.xiaonuo.biz.modular.sealborrow.mapper.BizSealBorrowMapper;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowAddParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowEditParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowIdParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowPageParam;
import vip.xiaonuo.biz.modular.sealborrow.service.BizSealBorrowService;

import java.util.Date;
import java.util.List;

/**
 * 印章借用Service接口实现类
 *
 * @author wsx
 * @date  2025/01/24 14:41
 **/
@Service
public class BizSealBorrowServiceImpl extends ServiceImpl<BizSealBorrowMapper, BizSealBorrow> implements BizSealBorrowService {

    @Resource
    private BizSealService bizSealService;

    @Override
    public Page<BizSealBorrow> page(BizSealBorrowPageParam bizSealBorrowPageParam) {
        QueryWrapper<BizSealBorrow> queryWrapper = new QueryWrapper<BizSealBorrow>().checkSqlInjection();

        if (ObjectUtil.isNotEmpty(bizSealBorrowPageParam.getSearchKey())) {
            String searchKey = "%" + bizSealBorrowPageParam.getSearchKey() + "%";
            queryWrapper.and(wrapper ->
                    wrapper
                            // 关联 BIZ_CAR 表
                            .apply("EXISTS (SELECT 1 FROM BIZ_SEAL WHERE BIZ_SEAL_BORROW.SEAL_ID = BIZ_SEAL.ID AND BIZ_SEAL.SEAL_NAME LIKE {0})", searchKey)
                            .or()
                            // 关联 SYS_USER 表
                            .apply("EXISTS (SELECT 1 FROM SYS_USER WHERE SYS_USER.ID = BIZ_SEAL_BORROW.BORROW_ID AND SYS_USER.NAME LIKE {0})", searchKey)
            );
        }
        //注释掉，展示借用记录
//        queryWrapper.and(i -> i.apply(" RETURN_TIME IS NULL"));
        if(ObjectUtil.isAllNotEmpty(bizSealBorrowPageParam.getSortField(), bizSealBorrowPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizSealBorrowPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizSealBorrowPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizSealBorrowPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizSealBorrow::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizSealBorrowAddParam bizSealBorrowAddParam) {
        BizSeal bizSeal = bizSealService.queryEntity(bizSealBorrowAddParam.getSealId());
        if (bizSeal.getBorrowStatus()){
            throw new CommonException("该印章已被借用，请选择其他印章");
        }
        if (!bizSeal.getSealUserStatus()){
            throw new CommonException("该印章已被停用，请选择其他印章");
        }
        BizSealBorrow bizSealBorrow = BeanUtil.toBean(bizSealBorrowAddParam, BizSealBorrow.class);
        if(ObjectUtil.isEmpty(bizSealBorrowAddParam.getBorrowTime())){
            bizSealBorrow.setBorrowTime(new Date());
        }else {
            bizSealBorrow.setBorrowTime(bizSealBorrowAddParam.getBorrowTime());
        }
        this.save(bizSealBorrow);
        bizSeal.setBorrowStatus(true);
        bizSealService.updateById(bizSeal);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizSealBorrowEditParam bizSealBorrowEditParam) {
        BizSealBorrow bizSealBorrow = this.queryEntity(bizSealBorrowEditParam.getId());
        BeanUtil.copyProperties(bizSealBorrowEditParam, bizSealBorrow);
        if(ObjectUtil.isEmpty(bizSealBorrowEditParam.getReturnTime())){
            bizSealBorrow.setReturnTime(new Date());
        }else {
            bizSealBorrow.setReturnTime(bizSealBorrowEditParam.getReturnTime());
        }

        this.updateById(bizSealBorrow);
        BizSeal bizSeal = bizSealService.queryEntity(bizSealBorrow.getSealId());
        bizSeal.setBorrowStatus(false);
        bizSealService.updateById(bizSeal);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizSealBorrowIdParam> bizSealBorrowIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizSealBorrowIdParamList, BizSealBorrowIdParam::getId));
    }

    @Override
    public BizSealBorrow detail(BizSealBorrowIdParam bizSealBorrowIdParam) {
        return this.queryEntity(bizSealBorrowIdParam.getId());
    }

    @Override
    public BizSealBorrow queryEntity(String id) {
        BizSealBorrow bizSealBorrow = this.getById(id);
        if(ObjectUtil.isEmpty(bizSealBorrow)) {
            throw new CommonException("印章借用不存在，id值为：{}", id);
        }
        return bizSealBorrow;
    }

    @Override
    public void sealReturn(BizSealBorrowIdParam bizSealBorrowIdParam) {
        BizSealBorrow bizSealBorrow = queryEntity(bizSealBorrowIdParam.getId());

    }

}
