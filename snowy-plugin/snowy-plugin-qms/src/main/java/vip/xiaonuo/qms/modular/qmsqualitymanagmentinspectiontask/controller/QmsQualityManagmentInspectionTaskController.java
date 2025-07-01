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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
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
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity.QmsQualityManagmentInspectionTask;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.QmsQualityManagmentInspectionTaskService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 质量管理_任务执行_模块管理控制器
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 */
@Tag(name = "质量管理_任务执行控制器")
@RestController
@Validated
public class QmsQualityManagmentInspectionTaskController {

    @Resource
    private QmsQualityManagmentInspectionTaskService qmsQualityManagmentInspectionTaskService;

    /**
     * 获取质量管理_任务执行_模块管理分页
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    @Operation(summary = "获取质量管理_任务执行分页")
    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/page")
    @GetMapping("/qms/qualitymanagmentinspectiontask/page")
    public CommonResult<Page<QmsQualityManagmentInspectionTask>> page(QmsQualityManagmentInspectionTaskPageParam qmsQualityManagmentInspectionTaskPageParam) {
        return CommonResult.data(qmsQualityManagmentInspectionTaskService.page(qmsQualityManagmentInspectionTaskPageParam));
    }

    /**
     * 添加质量管理_任务执行_模块管理
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    @Operation(summary = "添加质量管理_任务执行")
    @CommonLog("添加质量管理_任务执行")
    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/add")
    @PostMapping("/qms/qualitymanagmentinspectiontask/add")
    public CommonResult<String> add(@RequestBody @Valid QmsQualityManagmentInspectionTaskAddParam qmsQualityManagmentInspectionTaskAddParam) {
        qmsQualityManagmentInspectionTaskService.add(qmsQualityManagmentInspectionTaskAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质量管理_任务执行_模块管理
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    @Operation(summary = "编辑质量管理_任务执行")
    @CommonLog("编辑质量管理_任务执行")
    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/edit")
    @PostMapping("/qms/qualitymanagmentinspectiontask/edit")
    public CommonResult<String> edit(@RequestBody @Valid List<QmsQualityManagmentInspectionTaskEditParam> qmsQualityManagmentInspectionTaskEditParamList) {
        qmsQualityManagmentInspectionTaskService.edit(qmsQualityManagmentInspectionTaskEditParamList);
        return CommonResult.ok();
    }

    /**
     * 删除质量管理_任务执行_模块管理
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    @Operation(summary = "删除质量管理_任务执行")
    @CommonLog("删除质量管理_任务执行")
    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/delete")
    @PostMapping("/qms/qualitymanagmentinspectiontask/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsQualityManagmentInspectionTaskIdParam> qmsQualityManagmentInspectionTaskIdParamList) {
        qmsQualityManagmentInspectionTaskService.delete(qmsQualityManagmentInspectionTaskIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质量管理_任务执行_模块管理详情
     *
     * @author zhangp
     * @date  2025/03/26 14:51
     */
    @Operation(summary = "获取质量管理_任务执行详情")
    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/detail")
    @GetMapping("/qms/qualitymanagmentinspectiontask/detail")
    public CommonResult<QmsQualityManagmentInspectionTask> detail(@Valid QmsQualityManagmentInspectionTaskIdParam qmsQualityManagmentInspectionTaskIdParam) {
        return CommonResult.data(qmsQualityManagmentInspectionTaskService.detail(qmsQualityManagmentInspectionTaskIdParam));
    }

    @Operation(summary = "获取所有可能工序名称")
    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/allProcessName")
    @GetMapping("/qms/qualitymanagmentinspectiontask/allProcessName")
    public CommonResult<List<String>> getAllProcessName(QmsQualityManagmentInspectionTaskPageParam pageParam) {
        return CommonResult.data(qmsQualityManagmentInspectionTaskService.getAllProcessName(pageParam));
    }

    /**
     * 批量生成质检任务
     */
//    @Operation(summary = "批量生成质量管理_任务")
//    @SaCheckPermission("/qms/qualitymanagmentinspectiontask/generate")
//    @PostMapping("/qms/qualitymanagmentinspectiontask/generate")
//    public CommonResult<String> generateTask(@RequestBody() JSONObject params){
//        return qmsQualityManagmentInspectionTaskService.generateTask(params);
//
//    }


}
