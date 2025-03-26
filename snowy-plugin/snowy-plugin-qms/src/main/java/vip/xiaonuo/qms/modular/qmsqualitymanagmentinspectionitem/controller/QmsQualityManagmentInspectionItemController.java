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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.controller;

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
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 质检明细小项表控制器
 *
 * @author zhangp
 * @date  2025/03/25 14:03
 */
@Tag(name = "质检明细小项表控制器")
@RestController
@Validated
public class QmsQualityManagmentInspectionItemController {

    @Resource
    private QmsQualityManagmentInspectionItemService qmsQualityManagmentInspectionItemService;

    /**
     * 获取质检明细小项表分页
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    @Operation(summary = "获取质检明细小项表分页")
    @SaCheckPermission("/qms/qualitymanagmentinspectionitem/page")
    @GetMapping("/qms/qualitymanagmentinspectionitem/page")
    public CommonResult<Page<QmsQualityManagmentInspectionItem>> page(QmsQualityManagmentInspectionItemPageParam qmsQualityManagmentInspectionItemPageParam) {
        return CommonResult.data(qmsQualityManagmentInspectionItemService.page(qmsQualityManagmentInspectionItemPageParam));
    }

    /**
     * 添加质检明细小项表
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    @Operation(summary = "添加质检明细小项表")
    @CommonLog("添加质检明细小项表")
    @SaCheckPermission("/qms/qualitymanagmentinspectionitem/add")
    @PostMapping("/qms/qualitymanagmentinspectionitem/add")
    public CommonResult<String> add(@RequestBody @Valid QmsQualityManagmentInspectionItemAddParam qmsQualityManagmentInspectionItemAddParam) {
        qmsQualityManagmentInspectionItemService.add(qmsQualityManagmentInspectionItemAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质检明细小项表
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    @Operation(summary = "编辑质检明细小项表")
    @CommonLog("编辑质检明细小项表")
    @SaCheckPermission("/qms/qualitymanagmentinspectionitem/edit")
    @PostMapping("/qms/qualitymanagmentinspectionitem/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsQualityManagmentInspectionItemEditParam qualityManagmentInspectionItemEditParam) {
        qmsQualityManagmentInspectionItemService.edit(qualityManagmentInspectionItemEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质检明细小项表
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    @Operation(summary = "删除质检明细小项表")
    @CommonLog("删除质检明细小项表")
    @SaCheckPermission("/qms/qualitymanagmentinspectionitem/delete")
    @PostMapping("/qms/qualitymanagmentinspectionitem/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsQualityManagmentInspectionItemIdParam> qmsQualityManagmentInspectionItemIdParamList) {
        qmsQualityManagmentInspectionItemService.delete(qmsQualityManagmentInspectionItemIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质检明细小项表详情
     *
     * @author zhangp
     * @date  2025/03/25 14:03
     */
    @Operation(summary = "获取质检明细小项表详情")
    @SaCheckPermission("/qms/qualitymanagmentinspectionitem/detail")
    @GetMapping("/qms/qualitymanagmentinspectionitem/detail")
    public CommonResult<QmsQualityManagmentInspectionItem> detail(@Valid QmsQualityManagmentInspectionItemIdParam qmsQualityManagmentInspectionItemIdParam) {
        return CommonResult.data(qmsQualityManagmentInspectionItemService.detail(qmsQualityManagmentInspectionItemIdParam));
    }

}
