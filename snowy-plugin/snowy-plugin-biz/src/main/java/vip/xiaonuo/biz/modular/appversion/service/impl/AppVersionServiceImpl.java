
package vip.xiaonuo.biz.modular.appversion.service.impl;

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
import vip.xiaonuo.biz.modular.appversion.entity.AppVersion;
import vip.xiaonuo.biz.modular.appversion.mapper.AppVersionMapper;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionAddParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionEditParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionIdParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionPageParam;
import vip.xiaonuo.biz.modular.appversion.service.AppVersionService;

import java.util.List;

/**
 * APP版本表Service接口实现类
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
@Service
public class AppVersionServiceImpl extends ServiceImpl<AppVersionMapper, AppVersion> implements AppVersionService {

    @Override
    public Page<AppVersion> page(AppVersionPageParam appVersionPageParam) {
        QueryWrapper<AppVersion> queryWrapper = new QueryWrapper<AppVersion>().checkSqlInjection();
        if(ObjectUtil.isAllNotEmpty(appVersionPageParam.getSortField(), appVersionPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(appVersionPageParam.getSortOrder());
            queryWrapper.orderBy(true, appVersionPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(appVersionPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(AppVersion::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(AppVersionAddParam appVersionAddParam) {
        AppVersion appVersion = BeanUtil.toBean(appVersionAddParam, AppVersion.class);
        this.save(appVersion);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(AppVersionEditParam appVersionEditParam) {
        AppVersion appVersion = this.queryEntity(appVersionEditParam.getId());
        appVersionEditParam.setVersionNo(appVersionEditParam.getNewVersionNo());
        BeanUtil.copyProperties(appVersionEditParam, appVersion);
        this.updateById(appVersion);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<AppVersionIdParam> appVersionIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(appVersionIdParamList, AppVersionIdParam::getId));
    }

    @Override
    public AppVersion detail(AppVersionIdParam appVersionIdParam) {
        return this.queryEntity(appVersionIdParam.getId());
    }

    @Override
    public AppVersion queryEntity(String id) {
        AppVersion appVersion = this.getById(id);
        if(ObjectUtil.isEmpty(appVersion)) {
            throw new CommonException("APP版本表不存在，id值为：{}", id);
        }
        return appVersion;
    }

    @Override
    public AppVersion getOne() {
        return this.getBaseMapper().selectOne(new QueryWrapper<AppVersion>(),true);
    }
}
