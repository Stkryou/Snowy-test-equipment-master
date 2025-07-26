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
package vip.xiaonuo.qms.modular.qmscommondefetiveitem.controller;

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
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.entity.QmsCommonDefetiveItem;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemAddParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemEditParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemIdParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.param.QmsCommonDefetiveItemPageParam;
import vip.xiaonuo.qms.modular.qmscommondefetiveitem.service.QmsCommonDefetiveItemService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * qms首末检不良明细表控制器
 *
 * @author zhangp
 * @date  2025/07/24 10:57
 */
@Tag(name = "qms首末检不良明细表控制器")
@RestController
@Validated
public class QmsCommonDefetiveItemController {

    @Resource
    private QmsCommonDefetiveItemService qmsCommonDefetiveItemService;

    /**
     * 获取qms首末检不良明细表分页
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    @Operation(summary = "获取qms首末检不良明细表分页")
    @SaCheckPermission("/qms/qmscommondefetiveitem/page")
    @GetMapping("/qms/qmscommondefetiveitem/page")
    public CommonResult<Page<QmsCommonDefetiveItem>> page(QmsCommonDefetiveItemPageParam qmsCommonDefetiveItemPageParam) {
        return CommonResult.data(qmsCommonDefetiveItemService.page(qmsCommonDefetiveItemPageParam));
    }

    /**
     * 添加qms首末检不良明细表
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    @Operation(summary = "添加qms首末检不良明细表")
    @CommonLog("添加qms首末检不良明细表")
    @SaCheckPermission("/qms/qmscommondefetiveitem/add")
    @PostMapping("/qms/qmscommondefetiveitem/add")
    public CommonResult<String> add(@RequestBody @Valid QmsCommonDefetiveItemAddParam qmsCommonDefetiveItemAddParam) {
        qmsCommonDefetiveItemService.add(qmsCommonDefetiveItemAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑qms首末检不良明细表
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    @Operation(summary = "编辑qms首末检不良明细表")
    @CommonLog("编辑qms首末检不良明细表")
    @SaCheckPermission("/qms/qmscommondefetiveitem/edit")
    @PostMapping("/qms/qmscommondefetiveitem/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsCommonDefetiveItemEditParam qmsCommonDefetiveItemEditParam) {
        qmsCommonDefetiveItemService.edit(qmsCommonDefetiveItemEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除qms首末检不良明细表
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    @Operation(summary = "删除qms首末检不良明细表")
    @CommonLog("删除qms首末检不良明细表")
    @SaCheckPermission("/qms/qmscommondefetiveitem/delete")
    @PostMapping("/qms/qmscommondefetiveitem/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsCommonDefetiveItemIdParam> qmsCommonDefetiveItemIdParamList) {
        qmsCommonDefetiveItemService.delete(qmsCommonDefetiveItemIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取qms首末检不良明细表详情
     *
     * @author zhangp
     * @date  2025/07/24 10:57
     */
    @Operation(summary = "获取qms首末检不良明细表详情")
    @SaCheckPermission("/qms/qmscommondefetiveitem/detail")
    @GetMapping("/qms/qmscommondefetiveitem/detail")
    public CommonResult<QmsCommonDefetiveItem> detail(@Valid QmsCommonDefetiveItemIdParam qmsCommonDefetiveItemIdParam) {
        return CommonResult.data(qmsCommonDefetiveItemService.detail(qmsCommonDefetiveItemIdParam));
    }

}
