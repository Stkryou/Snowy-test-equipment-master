
package vip.xiaonuo.biz.modular.appversion.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.appversion.entity.AppVersion;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionAddParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionEditParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionIdParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionPageParam;

import java.util.List;

/**
 * APP版本表Service接口
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
public interface AppVersionService extends IService<AppVersion> {

    /**
     * 获取APP版本表分页
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    Page<AppVersion> page(AppVersionPageParam appVersionPageParam);

    /**
     * 添加APP版本表
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    void add(AppVersionAddParam appVersionAddParam);

    /**
     * 编辑APP版本表
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    void edit(AppVersionEditParam appVersionEditParam);

    /**
     * 删除APP版本表
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    void delete(List<AppVersionIdParam> appVersionIdParamList);

    /**
     * 获取APP版本表详情
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    AppVersion detail(AppVersionIdParam appVersionIdParam);

    /**
     * 获取APP版本表详情
     *
     * @author yong
     * @date  2024/10/04 14:12
     **/
    AppVersion queryEntity(String id);


    /**
     * 获取APP版本表记录
     *
     * @author yong
     * @date  2024/10/04 14:12
     **/
    AppVersion getOne();
}
