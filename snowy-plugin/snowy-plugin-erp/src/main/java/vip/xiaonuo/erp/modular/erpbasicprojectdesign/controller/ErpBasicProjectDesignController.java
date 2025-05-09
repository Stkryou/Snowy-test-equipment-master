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
package vip.xiaonuo.erp.modular.erpbasicprojectdesign.controller;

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
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.entity.ErpBasicProjectDesign;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignAddParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignEditParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignIdParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.param.ErpBasicProjectDesignPageParam;
import vip.xiaonuo.erp.modular.erpbasicprojectdesign.service.ErpBasicProjectDesignService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * ERP基础数据方案设计表控制器
 *
 * @author zhangp
 * @date  2025/04/28 17:18
 */
@Tag(name = "ERP基础数据方案设计表控制器")
@RestController
@Validated
public class ErpBasicProjectDesignController {

    @Resource
    private ErpBasicProjectDesignService erpBasicProjectDesignService;

    /**
     * 获取ERP基础数据方案设计表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    @Operation(summary = "获取ERP基础数据方案设计表分页")
    @SaCheckPermission("/erp/erpbasicprojectdesign/page")
    @GetMapping("/erp/erpbasicprojectdesign/page")
    public CommonResult<Page<ErpBasicProjectDesign>> page(ErpBasicProjectDesignPageParam erpBasicProjectDesignPageParam) {
        return CommonResult.data(erpBasicProjectDesignService.page(erpBasicProjectDesignPageParam));
    }

    /**
     * 添加ERP基础数据方案设计表
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    @Operation(summary = "添加ERP基础数据方案设计表")
    @CommonLog("添加ERP基础数据方案设计表")
    @SaCheckPermission("/erp/erpbasicprojectdesign/add")
    @PostMapping("/erp/erpbasicprojectdesign/add")
    public CommonResult<String> add(@RequestBody @Valid ErpBasicProjectDesignAddParam erpBasicProjectDesignAddParam) {
        erpBasicProjectDesignService.add(erpBasicProjectDesignAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑ERP基础数据方案设计表
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    @Operation(summary = "编辑ERP基础数据方案设计表")
    @CommonLog("编辑ERP基础数据方案设计表")
    @SaCheckPermission("/erp/erpbasicprojectdesign/edit")
    @PostMapping("/erp/erpbasicprojectdesign/edit")
    public CommonResult<String> edit(@RequestBody @Valid ErpBasicProjectDesignEditParam erpBasicProjectDesignEditParam) {
        erpBasicProjectDesignService.edit(erpBasicProjectDesignEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除ERP基础数据方案设计表
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    @Operation(summary = "删除ERP基础数据方案设计表")
    @CommonLog("删除ERP基础数据方案设计表")
    @SaCheckPermission("/erp/erpbasicprojectdesign/delete")
    @PostMapping("/erp/erpbasicprojectdesign/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<ErpBasicProjectDesignIdParam> erpBasicProjectDesignIdParamList) {
        erpBasicProjectDesignService.delete(erpBasicProjectDesignIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取ERP基础数据方案设计表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:18
     */
    @Operation(summary = "获取ERP基础数据方案设计表详情")
    @SaCheckPermission("/erp/erpbasicprojectdesign/detail")
    @GetMapping("/erp/erpbasicprojectdesign/detail")
    public CommonResult<ErpBasicProjectDesign> detail(@Valid ErpBasicProjectDesignIdParam erpBasicProjectDesignIdParam) {
        return CommonResult.data(erpBasicProjectDesignService.detail(erpBasicProjectDesignIdParam));
    }

    /**
     * 导入ERP基础数据方案设计表信息
     */
    @Operation(summary = "获取ERP基础数据方案设计表详情")
    @SaCheckPermission("/erp/erpbasicprojectdesign/import")
    @PostMapping("/erp/erpbasicprojectdesign/import")
    public CommonResult<JSONObject> importProjectDesign(MultipartFile file){
        return CommonResult.data(erpBasicProjectDesignService.importProjectDesign(file));
    }

}
