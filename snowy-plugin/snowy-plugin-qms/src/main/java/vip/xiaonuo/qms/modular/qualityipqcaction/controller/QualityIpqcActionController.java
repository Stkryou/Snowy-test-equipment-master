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
package vip.xiaonuo.qms.modular.qualityipqcaction.controller;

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
import vip.xiaonuo.qms.modular.qualityipqcaction.entity.QualityIpqcAction;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionAddParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionEditParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionIdParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.param.QualityIpqcActionPageParam;
import vip.xiaonuo.qms.modular.qualityipqcaction.service.QualityIpqcActionService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 质检IPQC执行控制器
 *
 * @author zhangp
 * @date  2025/05/23 16:33
 */
@Tag(name = "质检IPQC执行控制器")
@RestController
@Validated
public class QualityIpqcActionController {

    @Resource
    private QualityIpqcActionService qualityIpqcActionService;

    /**
     * 获取质检IPQC执行分页
     *
     * @author zhangp
     * @date  2025/05/23 16:33
     */
    @Operation(summary = "获取质检IPQC执行分页")
    @SaCheckPermission("/qms/qualityipqcaction/page")
    @GetMapping("/qms/qualityipqcaction/page")
    public CommonResult<Page<QualityIpqcAction>> page(QualityIpqcActionPageParam qualityIpqcActionPageParam) {
        return CommonResult.data(qualityIpqcActionService.page(qualityIpqcActionPageParam));
    }

    /**
     * 添加质检IPQC执行
     *
     * @author zhangp
     * @date  2025/05/23 16:33
     */
    @Operation(summary = "添加质检IPQC执行")
    @CommonLog("添加质检IPQC执行")
    @SaCheckPermission("/qms/qualityipqcaction/add")
    @PostMapping("/qms/qualityipqcaction/add")
    public CommonResult<String> add(@RequestBody @Valid QualityIpqcActionAddParam qualityIpqcActionAddParam) {
        qualityIpqcActionService.add(qualityIpqcActionAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质检IPQC执行
     *
     * @author zhangp
     * @date  2025/05/23 16:33
     */
    @Operation(summary = "编辑质检IPQC执行")
    @CommonLog("编辑质检IPQC执行")
    @SaCheckPermission("/qms/qualityipqcaction/edit")
    @PostMapping("/qms/qualityipqcaction/edit")
    public CommonResult<String> edit(@RequestBody @Valid QualityIpqcActionEditParam qualityIpqcActionEditParam) {
        qualityIpqcActionService.edit(qualityIpqcActionEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质检IPQC执行
     *
     * @author zhangp
     * @date  2025/05/23 16:33
     */
    @Operation(summary = "删除质检IPQC执行")
    @CommonLog("删除质检IPQC执行")
    @SaCheckPermission("/qms/qualityipqcaction/delete")
    @PostMapping("/qms/qualityipqcaction/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<QualityIpqcActionIdParam> qualityIpqcActionIdParamList) {
        qualityIpqcActionService.delete(qualityIpqcActionIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质检IPQC执行详情
     *
     * @author zhangp
     * @date  2025/05/23 16:33
     */
    @Operation(summary = "获取质检IPQC执行详情")
    @SaCheckPermission("/qms/qualityipqcaction/detail")
    @GetMapping("/qms/qualityipqcaction/detail")
    public CommonResult<QualityIpqcAction> detail(@Valid QualityIpqcActionIdParam qualityIpqcActionIdParam) {
        return CommonResult.data(qualityIpqcActionService.detail(qualityIpqcActionIdParam));
    }

}
