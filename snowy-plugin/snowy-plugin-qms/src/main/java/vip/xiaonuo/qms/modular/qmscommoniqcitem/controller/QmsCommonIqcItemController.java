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
package vip.xiaonuo.qms.modular.qmscommoniqcitem.controller;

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
import vip.xiaonuo.qms.modular.qmscommoniqcitem.entity.QmsCommonIqcItem;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemAddParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemEditParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemIdParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.param.QmsCommonIqcItemPageParam;
import vip.xiaonuo.qms.modular.qmscommoniqcitem.service.QmsCommonIqcItemService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * qms-IQC质检明细控制器
 *
 * @author zhangp
 * @date  2025/07/25 09:38
 */
@Tag(name = "qms-IQC质检明细控制器")
@RestController
@Validated
public class QmsCommonIqcItemController {

    @Resource
    private QmsCommonIqcItemService qmsCommonIqcItemService;

    /**
     * 获取qms-IQC质检明细分页
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    @Operation(summary = "获取qms-IQC质检明细分页")
    @SaCheckPermission("/qms/qmscommoniqcitem/page")
    @GetMapping("/qms/qmscommoniqcitem/page")
    public CommonResult<Page<QmsCommonIqcItem>> page(QmsCommonIqcItemPageParam qmsCommonIqcItemPageParam) {
        return CommonResult.data(qmsCommonIqcItemService.page(qmsCommonIqcItemPageParam));
    }

    /**
     * 添加qms-IQC质检明细
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    @Operation(summary = "添加qms-IQC质检明细")
    @CommonLog("添加qms-IQC质检明细")
    @SaCheckPermission("/qms/qmscommoniqcitem/add")
    @PostMapping("/qms/qmscommoniqcitem/add")
    public CommonResult<String> add(@RequestBody @Valid QmsCommonIqcItemAddParam qmsCommonIqcItemAddParam) {
        qmsCommonIqcItemService.add(qmsCommonIqcItemAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑qms-IQC质检明细
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    @Operation(summary = "编辑qms-IQC质检明细")
    @CommonLog("编辑qms-IQC质检明细")
    @SaCheckPermission("/qms/qmscommoniqcitem/edit")
    @PostMapping("/qms/qmscommoniqcitem/edit")
    public CommonResult<String> edit(@RequestBody @Valid QmsCommonIqcItemEditParam qmsCommonIqcItemEditParam) {
        qmsCommonIqcItemService.edit(qmsCommonIqcItemEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除qms-IQC质检明细
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    @Operation(summary = "删除qms-IQC质检明细")
    @CommonLog("删除qms-IQC质检明细")
    @SaCheckPermission("/qms/qmscommoniqcitem/delete")
    @PostMapping("/qms/qmscommoniqcitem/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QmsCommonIqcItemIdParam> qmsCommonIqcItemIdParamList) {
        qmsCommonIqcItemService.delete(qmsCommonIqcItemIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取qms-IQC质检明细详情
     *
     * @author zhangp
     * @date  2025/07/25 09:38
     */
    @Operation(summary = "获取qms-IQC质检明细详情")
    @SaCheckPermission("/qms/qmscommoniqcitem/detail")
    @GetMapping("/qms/qmscommoniqcitem/detail")
    public CommonResult<QmsCommonIqcItem> detail(@Valid QmsCommonIqcItemIdParam qmsCommonIqcItemIdParam) {
        return CommonResult.data(qmsCommonIqcItemService.detail(qmsCommonIqcItemIdParam));
    }

}
