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
package vip.xiaonuo.crm.modular.cluerecord.controller;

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
import vip.xiaonuo.crm.modular.cluerecord.entity.BizCrmClueRecord;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordAddParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordEditParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordIdParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordPageParam;
import vip.xiaonuo.crm.modular.cluerecord.service.BizCrmClueRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 线索跟进记录控制器
 *
 * @author wsx
 * @date  2025/02/22 16:10
 */
@Tag(name = "线索跟进记录控制器")
@RestController
@Validated
public class BizCrmClueRecordController {

    @Resource
    private BizCrmClueRecordService bizCrmClueRecordService;

    /**
     * 获取线索跟进记录分页
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    @Operation(summary = "获取线索跟进记录分页")
    @SaCheckPermission("/crm/cluerecord/page")
    @GetMapping("/crm/cluerecord/page")
    public CommonResult<Page<BizCrmClueRecord>> page(BizCrmClueRecordPageParam bizCrmClueRecordPageParam) {
        return CommonResult.data(bizCrmClueRecordService.page(bizCrmClueRecordPageParam));
    }

    /**
     * 添加线索跟进记录
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    @Operation(summary = "添加线索跟进记录")
    @CommonLog("添加线索跟进记录")
    @SaCheckPermission("/crm/cluerecord/add")
    @PostMapping("/crm/cluerecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizCrmClueRecordAddParam bizCrmClueRecordAddParam) {
        bizCrmClueRecordService.add(bizCrmClueRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑线索跟进记录
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    @Operation(summary = "编辑线索跟进记录")
    @CommonLog("编辑线索跟进记录")
    @SaCheckPermission("/crm/cluerecord/edit")
    @PostMapping("/crm/cluerecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCrmClueRecordEditParam bizCrmClueRecordEditParam) {
        bizCrmClueRecordService.edit(bizCrmClueRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除线索跟进记录
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    @Operation(summary = "删除线索跟进记录")
    @CommonLog("删除线索跟进记录")
    @SaCheckPermission("/crm/cluerecord/delete")
    @PostMapping("/crm/cluerecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCrmClueRecordIdParam> bizCrmClueRecordIdParamList) {
        bizCrmClueRecordService.delete(bizCrmClueRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取线索跟进记录详情
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    @Operation(summary = "获取线索跟进记录详情")
    @SaCheckPermission("/crm/cluerecord/detail")
    @GetMapping("/crm/cluerecord/detail")
    public CommonResult<BizCrmClueRecord> detail(@Valid BizCrmClueRecordIdParam bizCrmClueRecordIdParam) {
        return CommonResult.data(bizCrmClueRecordService.detail(bizCrmClueRecordIdParam));
    }

}
