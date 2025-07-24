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
package vip.xiaonuo.qms.modular.qmscommoninspectionitem.controller;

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
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.entity.QmsCommonInspectionItem;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemEditParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemIdParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.param.QmsCommonInspectionItemPageParam;
import vip.xiaonuo.qms.modular.qmscommoninspectionitem.service.QmsCommonInspectionItemService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * qms检验项目控制器
 *
 * @author zhangp
 * @date  2025/07/24 10:59
 */
@Tag(name = "qms检验项目控制器")
@RestController
@Validated
public class QmsCommonInspectionItemController {

    @Resource
    private QmsCommonInspectionItemService qmsCommonInspectionItemService;

    /**
     * 获取qms检验项目分页
     *
     * @author zhangp
     * @date  2025/07/24 10:59
     */
    @Operation(summary = "获取qms检验项目分页")
    @SaCheckPermission("/qms/qmscommoninspectionitem/page")
    @GetMapping("/qms/qmscommoninspectionitem/page")
    public CommonResult<Page<QmsCommonInspectionItem>> page(QmsCommonInspectionItemPageParam qmsCommonInspectionItemPageParam) {
        return CommonResult.data(qmsCommonInspectionItemService.page(qmsCommonInspectionItemPageParam));
    }

    /**
     * 添加qms检验项目
     *
     * @author zhangp
     * @date  2025/07/24 10:59
     */
    @Operation(summary = "添加qms检验项目")
    @CommonLog("添加qms检验项目")
    @SaCheckPermission("/qms/qmscommoninspectionitem/add")
    @PostMapping("/qms/qmscommoninspectionitem/add")
    public CommonResult<String> add(@RequestBody @Valid QmsCommonInspectionItemAddParam qmsCommonInspectionItemAddParam) {
        qmsCommonInspectionItemService.add(qmsCommonInspectionItemAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑qms检验项目
     *
     * @author zhangp
     * @date  2025/07/24 10:59
     */
    @Operation(summary = "编辑qms检验项目")
    @CommonLog("编辑qms检验项目")
    @SaCheckPermission("/qms/qmscommoninspectionitem/edit")
    @PostMapping("/qms/qmscommoninspectionitem/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsCommonInspectionItemEditParam qmsCommonInspectionItemEditParam) {
        qmsCommonInspectionItemService.edit(qmsCommonInspectionItemEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除qms检验项目
     *
     * @author zhangp
     * @date  2025/07/24 10:59
     */
    @Operation(summary = "删除qms检验项目")
    @CommonLog("删除qms检验项目")
    @SaCheckPermission("/qms/qmscommoninspectionitem/delete")
    @PostMapping("/qms/qmscommoninspectionitem/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsCommonInspectionItemIdParam> qmsCommonInspectionItemIdParamList) {
        qmsCommonInspectionItemService.delete(qmsCommonInspectionItemIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取qms检验项目详情
     *
     * @author zhangp
     * @date  2025/07/24 10:59
     */
    @Operation(summary = "获取qms检验项目详情")
    @SaCheckPermission("/qms/qmscommoninspectionitem/detail")
    @GetMapping("/qms/qmscommoninspectionitem/detail")
    public CommonResult<QmsCommonInspectionItem> detail(@Valid QmsCommonInspectionItemIdParam qmsCommonInspectionItemIdParam) {
        return CommonResult.data(qmsCommonInspectionItemService.detail(qmsCommonInspectionItemIdParam));
    }

}
