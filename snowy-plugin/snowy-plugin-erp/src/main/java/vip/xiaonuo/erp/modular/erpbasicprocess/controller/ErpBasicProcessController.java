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
package vip.xiaonuo.erp.modular.erpbasicprocess.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.erp.modular.erpbasicprocess.entity.ErpBasicProcess;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessAddParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessEditParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessIdParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessPageParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.service.ErpBasicProcessService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP基础数据生产工序表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:10
 */
@Tag(name = "ERP基础数据生产工序表控制器")
@RestController
@Validated
public class ErpBasicProcessController {

    @Resource
    private ErpBasicProcessService erpBasicProcessService;

    /**
     * 获取ERP基础数据生产工序表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    @Operation(summary = "获取ERP基础数据生产工序表分页")
    @SaCheckPermission("/erp/erpbasicprocess/page")
    @GetMapping("/erp/erpbasicprocess/page")
    public CommonResult<Page<ErpBasicProcess>> page(ErpBasicProcessPageParam erpBasicProcessPageParam) {
        return CommonResult.data(erpBasicProcessService.page(erpBasicProcessPageParam));
    }

    /**
     * 添加ERP基础数据生产工序表
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    @Operation(summary = "添加ERP基础数据生产工序表")
    @CommonLog("添加ERP基础数据生产工序表")
    @SaCheckPermission("/erp/erpbasicprocess/add")
    @PostMapping("/erp/erpbasicprocess/add")
    public CommonResult<String> add(@RequestBody @Valid ErpBasicProcessAddParam erpBasicProcessAddParam) {
        erpBasicProcessService.add(erpBasicProcessAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP基础数据生产工序表
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    @Operation(summary = "编辑ERP基础数据生产工序表")
    @CommonLog("编辑ERP基础数据生产工序表")
    @SaCheckPermission("/erp/erpbasicprocess/edit")
    @PostMapping("/erp/erpbasicprocess/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpBasicProcessEditParam erpBasicProcessEditParam) {
        erpBasicProcessService.edit(erpBasicProcessEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP基础数据生产工序表
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    @Operation(summary = "删除ERP基础数据生产工序表")
    @CommonLog("删除ERP基础数据生产工序表")
    @SaCheckPermission("/erp/erpbasicprocess/delete")
    @PostMapping("/erp/erpbasicprocess/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpBasicProcessIdParam> erpBasicProcessIdParamList) {
        erpBasicProcessService.delete(erpBasicProcessIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP基础数据生产工序表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    @Operation(summary = "获取ERP基础数据生产工序表详情")
    @SaCheckPermission("/erp/erpbasicprocess/detail")
    @GetMapping("/erp/erpbasicprocess/detail")
    public CommonResult<ErpBasicProcess> detail(@Valid ErpBasicProcessIdParam erpBasicProcessIdParam) {
        return CommonResult.data(erpBasicProcessService.detail(erpBasicProcessIdParam));
    }

    /**
     * 导入ERP基础数据生产工序表
     */
    @Operation(summary = "获取ERP基础数据生产工序表详情")
    @SaCheckPermission("/erp/erpbasicprocess/import")
    @PostMapping("/erp/erpbasicprocess/import")
    public CommonResult<JSONObject> importProcess(MultipartFile file) {
        return CommonResult.data(erpBasicProcessService.importProcess(file));
    }

}
