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
package vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.entity.QualityManagmentInspectionAction;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionAddParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionEditParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionIdParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.param.QualityManagmentInspectionActionPageParam;
import vip.xiaonuo.qms.modular.qualitymanagmentinspectionaction.service.QualityManagmentInspectionActionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.net.http.HttpResponse;
import java.util.List;

/**
 * 质检任务清单控制器
 *
 * @author zhangp
 * @date  2025/04/15 11:13
 */
@Tag(name = "质检任务清单控制器")
@RestController
@Validated
public class QualityManagmentInspectionActionController {

    @Resource
    private QualityManagmentInspectionActionService qualityManagmentInspectionActionService;

    /**
     * 获取质检任务清单分页
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    @Operation(summary = "获取质检任务清单分页")
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/page")
    @GetMapping("/qms/qualitymanagmentinspectionaction/page")
    public CommonResult<Page<QualityManagmentInspectionAction>> page(QualityManagmentInspectionActionPageParam qualityManagmentInspectionActionPageParam) {
        return CommonResult.data(qualityManagmentInspectionActionService.page(qualityManagmentInspectionActionPageParam));
    }

    /**
     * 添加质检任务清单
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    @Operation(summary = "添加质检任务清单")
    @CommonLog("添加质检任务清单")
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/add")
    @PostMapping("/qms/qualitymanagmentinspectionaction/add")
    public CommonResult<String> add(@RequestBody @Valid QualityManagmentInspectionActionAddParam qualityManagmentInspectionActionAddParam) {
        qualityManagmentInspectionActionService.add(qualityManagmentInspectionActionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质检任务清单
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    @Operation(summary = "编辑质检任务清单")
    @CommonLog("编辑质检任务清单")
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/edit")
    @PostMapping("/qms/qualitymanagmentinspectionaction/edit")
    public CommonResult<String> edit(@RequestBody @Valid QualityManagmentInspectionActionEditParam qualityManagmentInspectionActionEditParam) {
        qualityManagmentInspectionActionService.edit(qualityManagmentInspectionActionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质检任务清单
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    @Operation(summary = "删除质检任务清单")
    @CommonLog("删除质检任务清单")
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/delete")
    @PostMapping("/qms/qualitymanagmentinspectionaction/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QualityManagmentInspectionActionIdParam> qualityManagmentInspectionActionIdParamList) {
        qualityManagmentInspectionActionService.delete(qualityManagmentInspectionActionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质检任务清单详情
     *
     * @author zhangp
     * @date  2025/04/15 11:13
     */
    @Operation(summary = "获取质检任务清单详情")
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/detail")
    @GetMapping("/qms/qualitymanagmentinspectionaction/detail")
    public CommonResult<QualityManagmentInspectionAction> detail(@Valid QualityManagmentInspectionActionIdParam qualityManagmentInspectionActionIdParam) {
        return CommonResult.data(qualityManagmentInspectionActionService.detail(qualityManagmentInspectionActionIdParam));
    }

    /**
     * 生成质检任务清单及明细
     */
    // 生成质量管理_任务
    @Operation(summary = "批量生成质量管理_任务")
    // 权限校验
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/generate")
    // 请求方式为POST
    @PostMapping("/qms/qualitymanagmentinspectionaction/generate")
    // 请求参数为JSONObject类型
    public CommonResult<String> generateTask(@RequestBody() JSONObject params){
        // 调用qualityManagmentInspectionActionService的generateTask方法
        return qualityManagmentInspectionActionService.generateTask(params);
    }

    /**
     * 质检清单台账导出
     */
    @Operation(summary = "质检清单台账导出")
    @SaCheckPermission("/qms/qualitymanagmentinspectionaction/export")
    @PostMapping("/qms/qualitymanagmentinspectionaction/export")
    public void export(@RequestBody @Valid QualityManagmentInspectionAction action, HttpServletResponse response){
        qualityManagmentInspectionActionService.export(action, response);
    }

}
