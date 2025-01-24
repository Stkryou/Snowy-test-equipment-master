
package vip.xiaonuo.biz.modular.appversion.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.appversion.entity.AppVersion;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionAddParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionEditParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionIdParam;
import vip.xiaonuo.biz.modular.appversion.param.AppVersionPageParam;
import vip.xiaonuo.biz.modular.appversion.service.AppVersionService;

import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * APP版本表控制器
 *
 * @author yong
 * @date  2024/10/04 14:12
 */
@Tag(name = "APP版本表控制器")
@RestController
@Validated
public class AppVersionController {

    @Resource
    private AppVersionService appVersionService;

    /**
     * 获取APP版本表分页
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    @Operation(summary = "获取APP版本表分页")
    @SaCheckPermission("/biz/appversion/page")
    @GetMapping("/biz/appversion/page")
    public CommonResult<Page<AppVersion>> page(AppVersionPageParam appVersionPageParam) {
        return CommonResult.data(appVersionService.page(appVersionPageParam));
    }

    /**
     * 添加APP版本表
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    @Operation(summary = "添加APP版本表")
    @CommonLog("添加APP版本表")
    @SaCheckPermission("/biz/appversion/add")
    @PostMapping("/biz/appversion/add")
    public CommonResult<String> add(@RequestBody @Valid AppVersionAddParam appVersionAddParam) {
        appVersionService.add(appVersionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑APP版本表
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    @Operation(summary = "编辑APP版本表")
    @CommonLog("编辑APP版本表")
    @SaCheckPermission("/biz/appversion/edit")
    @PostMapping("/biz/appversion/edit")
    public CommonResult<String> edit(@RequestBody @Valid AppVersionEditParam appVersionEditParam) {
        appVersionService.edit(appVersionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除APP版本表
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    @Operation(summary = "删除APP版本表")
    @CommonLog("删除APP版本表")
    @SaCheckPermission("/biz/appversion/delete")
    @PostMapping("/biz/appversion/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<AppVersionIdParam> appVersionIdParamList) {
        appVersionService.delete(appVersionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取APP版本表详情
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    @Operation(summary = "获取APP版本表详情")
    @SaCheckPermission("/biz/appversion/detail")
    @GetMapping("/biz/appversion/detail")
    public CommonResult<AppVersion> detail(@Valid AppVersionIdParam appVersionIdParam) {
        return CommonResult.data(appVersionService.detail(appVersionIdParam));
    }

    /**
     * 获取APP版本表记录
     *
     * @author yong
     * @date  2024/10/04 14:12
     */
    @Operation(summary = "获取APP版本表记录")
    @GetMapping("/biz/appversion/getOne")
    public CommonResult<AppVersion> getOne() {
        return CommonResult.data(appVersionService.getOne());
    }

}
