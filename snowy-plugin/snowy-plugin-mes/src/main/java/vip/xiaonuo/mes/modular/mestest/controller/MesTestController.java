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
package vip.xiaonuo.mes.modular.mestest.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.mes.modular.mestest.entity.MesTest;
import vip.xiaonuo.mes.modular.mestest.param.MesTestAddParam;
import vip.xiaonuo.mes.modular.mestest.param.MesTestEditParam;
import vip.xiaonuo.mes.modular.mestest.param.MesTestIdParam;
import vip.xiaonuo.mes.modular.mestest.param.MesTestPageParam;
import vip.xiaonuo.mes.modular.mestest.service.MesTestService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * MES测试表控制器
 *
 * @author yong
 * @date  2025/03/04 15:12
 */
@Tag(name = "MES测试表控制器")
@RestController
@Validated
public class MesTestController {

    @Resource
    private MesTestService mesTestService;

    /**
     * 获取MES测试表分页
     *
     * @author yong
     * @date  2025/03/04 15:12
     */
    @Operation(summary = "获取MES测试表分页")
//    @SaCheckPermission("/mes/mestest/page")
    @GetMapping("/mes/mestest/page")
    public CommonResult<Page<MesTest>> page(MesTestPageParam mesTestPageParam) {
        return CommonResult.data(mesTestService.page(mesTestPageParam));
    }

    /**
     * 添加MES测试表
     *
     * @author yong
     * @date  2025/03/04 15:12
     */
    @Operation(summary = "添加MES测试表")
    @CommonLog("添加MES测试表")
//    @SaCheckPermission("/mes/mestest/add")
    @PostMapping("/mes/mestest/add")
    public CommonResult<String> add(@RequestBody MesTestAddParam mesTestAddParam) {
       mesTestService.add(mesTestAddParam);
        return CommonResult.ok();
    }



//    /**
//     * 添加MES测试表
//     *
//     * @author yong
//     * @date  2025/03/04 15:12
//     */
//    @Operation(summary = "添加MES测试表")
//    @CommonLog("添加MES测试表")
//    //@SaCheckPermission("/mes/mestest/add")
//    @PostMapping("/mes/mestest/add")
//    public CommonResult<String> add(@RequestPart("file") MultipartFile file) {
//        mesTestService.add(file);
//        return CommonResult.ok();
//    }

    /**
     * 编辑MES测试表
     *
     * @author yong
     * @date  2025/03/04 15:12
     */
    @Operation(summary = "编辑MES测试表")
    @CommonLog("编辑MES测试表")
    @SaCheckPermission("/mes/mestest/edit")
    @PostMapping("/mes/mestest/edit")
    public CommonResult<String> edit(@RequestBody @Valid MesTestEditParam mesTestEditParam) {
        mesTestService.edit(mesTestEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除MES测试表
     *
     * @author yong
     * @date  2025/03/04 15:12
     */
    @Operation(summary = "删除MES测试表")
    @CommonLog("删除MES测试表")
    @SaCheckPermission("/mes/mestest/delete")
    @PostMapping("/mes/mestest/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<MesTestIdParam> mesTestIdParamList) {
        mesTestService.delete(mesTestIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取MES测试表详情
     *
     * @author yong
     * @date  2025/03/04 15:12
     */
    @Operation(summary = "获取MES测试表详情")
//    @SaCheckPermission("/mes/mestest/detail")
    @GetMapping("/mes/mestest/detail")
    public CommonResult<Map<String, List<Map<String, Object>>>> detail(@Valid MesTestIdParam mesTestIdParam) throws IOException {
        return CommonResult.data(mesTestService.detail(mesTestIdParam));
    }

}
