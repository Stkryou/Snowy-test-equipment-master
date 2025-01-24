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
package vip.xiaonuo.biz.modular.oafile.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.oafile.mapper.BizCarFileMapper;
import vip.xiaonuo.biz.modular.oafile.param.BizCarFileAddParam;
import vip.xiaonuo.biz.modular.oafile.param.BizCarFileEditParam;
import vip.xiaonuo.biz.modular.oafile.param.BizCarFileIdParam;
import vip.xiaonuo.biz.modular.oafile.param.BizCarFilePageParam;
import vip.xiaonuo.biz.modular.oafile.service.BizOAFileService;

import java.util.List;

/**
 * 车辆附件Service接口实现类
 *
 * @author WSX
 * @date  2025/01/23 16:39
 **/
@Service
public class BizOAFileServiceImpl extends ServiceImpl<BizCarFileMapper, BizOAFile> implements BizOAFileService {


    @Override
    public Page<BizOAFile> page(BizCarFilePageParam bizCarFilePageParam) {
        QueryWrapper<BizOAFile> queryWrapper = new QueryWrapper<BizOAFile>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(bizCarFilePageParam.getSortField(), bizCarFilePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizCarFilePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizCarFilePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizCarFilePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizOAFile::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizCarFileAddParam bizCarFileAddParam) {
        BizOAFile bizOAFile = BeanUtil.toBean(bizCarFileAddParam, BizOAFile.class);
        this.save(bizOAFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizCarFileEditParam bizCarFileEditParam) {
        BizOAFile bizOAFile = this.queryEntity(bizCarFileEditParam.getId());
        BeanUtil.copyProperties(bizCarFileEditParam, bizOAFile);
        this.updateById(bizOAFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizCarFileIdParam> bizCarFileIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizCarFileIdParamList, BizCarFileIdParam::getId));
    }

    @Override
    public BizOAFile detail(BizCarFileIdParam bizCarFileIdParam) {
        return this.queryEntity(bizCarFileIdParam.getId());
    }

    @Override
    public BizOAFile queryEntity(String id) {
        BizOAFile bizOAFile = this.getById(id);
        if(ObjectUtil.isEmpty(bizOAFile)) {
            throw new CommonException("车辆附件不存在，id值为：{}", id);
        }
        return bizOAFile;
    }

    @Override
    public void removeByParentId(String parentId) {
        QueryWrapper<BizOAFile> bizOAFileQueryWrapper = new QueryWrapper<>();
        bizOAFileQueryWrapper.lambda().eq(BizOAFile::getParentId, parentId);
        this.remove(bizOAFileQueryWrapper);
    }

    @Override
    public List<BizOAFile> listByParentId(String id) {
        QueryWrapper<BizOAFile> bizOAFileQueryWrapper = new QueryWrapper<>();
        bizOAFileQueryWrapper.lambda().eq(BizOAFile::getParentId, id);
        if(ObjectUtil.isNotEmpty(this.list(bizOAFileQueryWrapper))) {
            return this.list(bizOAFileQueryWrapper);
        }
        return CollUtil.newArrayList();
    }

}
