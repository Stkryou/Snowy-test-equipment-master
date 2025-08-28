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
package vip.xiaonuo.biz.modular.traininguserrecord.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.trainingscheme.entity.BizTrainingScheme;
import vip.xiaonuo.biz.modular.trainingscheme.service.BizTrainingSchemeService;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.service.BizUserService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.traininguserrecord.entity.BizTrainingUserRecord;
import vip.xiaonuo.biz.modular.traininguserrecord.mapper.BizTrainingUserRecordMapper;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordAddParam;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordEditParam;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordIdParam;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordPageParam;
import vip.xiaonuo.biz.modular.traininguserrecord.service.BizTrainingUserRecordService;

import java.math.BigDecimal;
import java.util.List;

/**
 * 用户培训记录Service接口实现类
 *
 * @author wsx
 * @date  2025/08/28 17:46
 **/
@Service
public class BizTrainingUserRecordServiceImpl extends ServiceImpl<BizTrainingUserRecordMapper, BizTrainingUserRecord> implements BizTrainingUserRecordService {

    @Resource
    private BizTrainingSchemeService bizTrainingSchemeService;

    @Resource
    private BizUserService bizUserService;

    @Override
    public Page<BizTrainingUserRecord> page(BizTrainingUserRecordPageParam bizTrainingUserRecordPageParam) {
        QueryWrapper<BizTrainingUserRecord> queryWrapper = new QueryWrapper<BizTrainingUserRecord>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizTrainingUserRecordPageParam.getSchemeId())) {
            queryWrapper.lambda().eq(BizTrainingUserRecord::getSchemeId, bizTrainingUserRecordPageParam.getSchemeId());
        }
        if(ObjectUtil.isAllNotEmpty(bizTrainingUserRecordPageParam.getSortField(), bizTrainingUserRecordPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizTrainingUserRecordPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizTrainingUserRecordPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizTrainingUserRecordPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizTrainingUserRecord::getId);
        }
        if(ObjectUtil.isNotEmpty(bizTrainingUserRecordPageParam.getUserName())){
            QueryWrapper<BizUser> bizUserQueryWrapper = new QueryWrapper<>();
            bizUserQueryWrapper.lambda().like(BizUser::getName, bizTrainingUserRecordPageParam.getUserName());
            List<BizUser> list = bizUserService.list(bizUserQueryWrapper);
            if (CollUtil.isNotEmpty(list)){
                queryWrapper.lambda().in(BizTrainingUserRecord::getUserId, CollStreamUtil.toList(list, BizUser::getId));
            }else {
                return new Page<>();
            }
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizTrainingUserRecordAddParam bizTrainingUserRecordAddParam) {
        QueryWrapper<BizTrainingUserRecord> bizTrainingUserRecordQueryWrapper = new QueryWrapper<>();
        bizTrainingUserRecordQueryWrapper.lambda().eq(BizTrainingUserRecord::getSchemeId, bizTrainingUserRecordAddParam.getSchemeId());
        bizTrainingUserRecordQueryWrapper.lambda().eq(BizTrainingUserRecord::getUserId, bizTrainingUserRecordAddParam.getUserId());
        if (this.count(bizTrainingUserRecordQueryWrapper)>0){
            throw new CommonException("该用户已参与该培训");
        }
        BizTrainingUserRecord bizTrainingUserRecord = BeanUtil.toBean(bizTrainingUserRecordAddParam, BizTrainingUserRecord.class);
        BizTrainingScheme bizTrainingScheme = bizTrainingSchemeService.queryEntity(bizTrainingUserRecordAddParam.getSchemeId());
        if (ObjectUtil.isEmpty(bizTrainingUserRecordAddParam.getScores())){
            throw new CommonException("分数不能为空");
        }
        if (bizTrainingScheme.getPassScore().compareTo(bizTrainingUserRecordAddParam.getScores())<0){
            bizTrainingUserRecord.setResult(0);
        }else {
            bizTrainingUserRecord.setResult(1);
        }
        this.save(bizTrainingUserRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizTrainingUserRecordEditParam bizTrainingUserRecordEditParam) {
        BizTrainingUserRecord bizTrainingUserRecord = this.queryEntity(bizTrainingUserRecordEditParam.getId());
        BeanUtil.copyProperties(bizTrainingUserRecordEditParam, bizTrainingUserRecord);
        BizTrainingScheme bizTrainingScheme = bizTrainingSchemeService.queryEntity(bizTrainingUserRecordEditParam.getSchemeId());
        if (ObjectUtil.isEmpty(bizTrainingUserRecordEditParam.getScores())){
            throw new CommonException("分数不能为空");
        }
        if (bizTrainingScheme.getPassScore().compareTo(bizTrainingUserRecordEditParam.getScores())<0){
            bizTrainingUserRecord.setMakeUpResult(0);
        }else {
            bizTrainingUserRecord.setMakeUpResult(1);
        }
        this.updateById(bizTrainingUserRecord);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizTrainingUserRecordIdParam> bizTrainingUserRecordIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizTrainingUserRecordIdParamList, BizTrainingUserRecordIdParam::getId));
    }

    @Override
    public BizTrainingUserRecord detail(BizTrainingUserRecordIdParam bizTrainingUserRecordIdParam) {
        return this.queryEntity(bizTrainingUserRecordIdParam.getId());
    }

    @Override
    public BizTrainingUserRecord queryEntity(String id) {
        BizTrainingUserRecord bizTrainingUserRecord = this.getById(id);
        if(ObjectUtil.isEmpty(bizTrainingUserRecord)) {
            throw new CommonException("用户培训记录不存在，id值为：{}", id);
        }
        return bizTrainingUserRecord;
    }

}
