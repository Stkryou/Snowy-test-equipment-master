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
package vip.xiaonuo.qms.modular.qmscommonprocessinspection.controller;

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
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.entity.QmsCommonProcessInspection;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionAddParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionEditParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionIdParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.param.QmsCommonProcessInspectionPageParam;
import vip.xiaonuo.qms.modular.qmscommonprocessinspection.service.QmsCommonProcessInspectionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * qms过程巡检控制器
 *
 * @author zhangp
 * @date  2025/07/24 10:58
 */
@Tag(name = "qms过程巡检控制器")
@RestController
@Validated
public class QmsCommonProcessInspectionController {

    @Resource
    private QmsCommonProcessInspectionService qmsCommonProcessInspectionService;

    /**
     * 获取qms过程巡检分页
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    @Operation(summary = "获取qms过程巡检分页")
    @SaCheckPermission("/qms/qmscommonprocessinspection/page")
    @GetMapping("/qms/qmscommonprocessinspection/page")
    public CommonResult<Page<QmsCommonProcessInspection>> page(QmsCommonProcessInspectionPageParam qmsCommonProcessInspectionPageParam) {
        return CommonResult.data(qmsCommonProcessInspectionService.page(qmsCommonProcessInspectionPageParam));
    }

    /**
     * 添加qms过程巡检
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    @Operation(summary = "添加qms过程巡检")
    @CommonLog("添加qms过程巡检")
    @SaCheckPermission("/qms/qmscommonprocessinspection/add")
    @PostMapping("/qms/qmscommonprocessinspection/add")
    public CommonResult<String> add(@RequestBody @Valid QmsCommonProcessInspectionAddParam qmsCommonProcessInspectionAddParam) {
        qmsCommonProcessInspectionService.add(qmsCommonProcessInspectionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑qms过程巡检
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    @Operation(summary = "编辑qms过程巡检")
    @CommonLog("编辑qms过程巡检")
    @SaCheckPermission("/qms/qmscommonprocessinspection/edit")
    @PostMapping("/qms/qmscommonprocessinspection/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsCommonProcessInspectionEditParam qmsCommonProcessInspectionEditParam) {
        qmsCommonProcessInspectionService.edit(qmsCommonProcessInspectionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除qms过程巡检
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    @Operation(summary = "删除qms过程巡检")
    @CommonLog("删除qms过程巡检")
    @SaCheckPermission("/qms/qmscommonprocessinspection/delete")
    @PostMapping("/qms/qmscommonprocessinspection/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsCommonProcessInspectionIdParam> qmsCommonProcessInspectionIdParamList) {
        qmsCommonProcessInspectionService.delete(qmsCommonProcessInspectionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取qms过程巡检详情
     *
     * @author zhangp
     * @date  2025/07/24 10:58
     */
    @Operation(summary = "获取qms过程巡检详情")
    @SaCheckPermission("/qms/qmscommonprocessinspection/detail")
    @GetMapping("/qms/qmscommonprocessinspection/detail")
    public CommonResult<QmsCommonProcessInspection> detail(@Valid QmsCommonProcessInspectionIdParam qmsCommonProcessInspectionIdParam) {
        return CommonResult.data(qmsCommonProcessInspectionService.detail(qmsCommonProcessInspectionIdParam));
    }

}
