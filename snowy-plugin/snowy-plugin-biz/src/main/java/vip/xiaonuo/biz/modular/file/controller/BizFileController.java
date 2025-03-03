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
package vip.xiaonuo.biz.modular.file.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.file.entity.BizFile;
import vip.xiaonuo.biz.modular.file.param.BizFileAddParam;
import vip.xiaonuo.biz.modular.file.param.BizFileEditParam;
import vip.xiaonuo.biz.modular.file.param.BizFileIdParam;
import vip.xiaonuo.biz.modular.file.param.BizFilePageParam;
import vip.xiaonuo.biz.modular.file.service.BizFileService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.dev.api.DevConfigApi;

import java.io.IOException;
import java.util.List;

/**
 * OA文件控制器
 *
 * @author wsx
 * @date  2025/01/20 15:45
 */
@Tag(name = "OA文件控制器")
@RestController
@Validated
public class BizFileController {

    /** 默认文件引擎 */
    private static final String SNOWY_SYS_DEFAULT_FILE_ENGINE_KEY = "SNOWY_SYS_DEFAULT_FILE_ENGINE";

    @Resource
    private DevConfigApi devConfigApi;
    @Resource
    private BizFileService bizFileService;

    /**
     * 获取OA文件分页
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    @Operation(summary = "获取OA文件分页")
    @SaCheckPermission("/biz/file/page")
    @GetMapping("/biz/file/page")
    public CommonResult<Page<BizFile>> page(BizFilePageParam bizFilePageParam) {
        return CommonResult.data(bizFileService.page(bizFilePageParam));
    }

    /**
     * 添加OA文件
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    @Operation(summary = "添加OA文件")
    @CommonLog("添加OA文件")
    @SaCheckPermission("/biz/file/add")
    @PostMapping("/biz/file/add")
    public CommonResult<String> add(@RequestBody @Valid BizFileAddParam bizFileAddParam) {
        bizFileService.add(bizFileAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑OA文件
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    @Operation(summary = "编辑OA文件")
    @CommonLog("编辑OA文件")
    @SaCheckPermission("/biz/file/edit")
    @PostMapping("/biz/file/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizFileEditParam bizFileEditParam) {
        bizFileService.edit(bizFileEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除OA文件
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    @Operation(summary = "删除OA文件")
    @CommonLog("删除OA文件")
    @SaCheckPermission("/biz/file/delete")
    @PostMapping("/biz/file/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizFileIdParam> bizFileIdParamList) {
        bizFileService.delete(bizFileIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取OA文件详情
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    @Operation(summary = "获取OA文件详情")
    @SaCheckPermission("/biz/file/detail")
    @GetMapping("/biz/file/detail")
    public CommonResult<BizFile> detail(@Valid BizFileIdParam bizFileIdParam) {
        return CommonResult.data(bizFileService.detail(bizFileIdParam));
    }


    /**
     * 动态上传文件返回url
     *
     * @author xuyuxiang
     * @date 2021/10/13 14:01
     **/
    @ApiOperationSupport(order = 2)
    @Operation(summary = "动态上传文件返回url")
    @CommonLog("动态上传文件返回url")
    @PostMapping("/biz/file/uploadDynamicReturnUrl")
    public CommonResult<BizFile> uploadDynamicReturnUrl(@RequestPart("file") MultipartFile file, @RequestParam("categoryId") String categoryId) {
        return CommonResult.data(bizFileService.uploadReturnUrl(categoryId,devConfigApi.getValueByKey(SNOWY_SYS_DEFAULT_FILE_ENGINE_KEY), file));
    }


    /**
     * 下载文件
     *
     * @author xuyuxiang
     * @date 2022/6/21 15:44
     **/
    @ApiOperationSupport(order = 13)
    @Operation(summary = "下载文件")
    @CommonLog("下载文件")
    @GetMapping(value = "/biz/file/download", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void download(@Valid BizFileIdParam devFileIdParam, HttpServletResponse response) throws IOException {
        bizFileService.download(devFileIdParam, response);
    }

}
