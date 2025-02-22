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
package vip.xiaonuo.crm.modular.crmbusinessfollowrecord.controller;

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
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.entity.BizCrmBusinessFollowRecord;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordAddParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordEditParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordIdParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.param.BizCrmBusinessFollowRecordPageParam;
import vip.xiaonuo.crm.modular.crmbusinessfollowrecord.service.BizCrmBusinessFollowRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 商机跟进记录控制器
 *
 * @author wsx
 * @date  2025/02/22 19:23
 */
@Tag(name = "商机跟进记录控制器")
@RestController
@Validated
public class BizCrmBusinessFollowRecordController {

    @Resource
    private BizCrmBusinessFollowRecordService bizCrmBusinessFollowRecordService;

    /**
     * 获取商机跟进记录分页
     *
     * @author wsx
     * @date  2025/02/22 19:23
     */
    @Operation(summary = "获取商机跟进记录分页")
    @SaCheckPermission("/crm/crmbusinessfollowrecord/page")
    @GetMapping("/crm/crmbusinessfollowrecord/page")
    public CommonResult<Page<BizCrmBusinessFollowRecord>> page(BizCrmBusinessFollowRecordPageParam bizCrmBusinessFollowRecordPageParam) {
        return CommonResult.data(bizCrmBusinessFollowRecordService.page(bizCrmBusinessFollowRecordPageParam));
    }

    /**
     * 添加商机跟进记录
     *
     * @author wsx
     * @date  2025/02/22 19:23
     */
    @Operation(summary = "添加商机跟进记录")
    @CommonLog("添加商机跟进记录")
    @SaCheckPermission("/crm/crmbusinessfollowrecord/add")
    @PostMapping("/crm/crmbusinessfollowrecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizCrmBusinessFollowRecordAddParam bizCrmBusinessFollowRecordAddParam) {
        bizCrmBusinessFollowRecordService.add(bizCrmBusinessFollowRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑商机跟进记录
     *
     * @author wsx
     * @date  2025/02/22 19:23
     */
    @Operation(summary = "编辑商机跟进记录")
    @CommonLog("编辑商机跟进记录")
    @SaCheckPermission("/crm/crmbusinessfollowrecord/edit")
    @PostMapping("/crm/crmbusinessfollowrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizCrmBusinessFollowRecordEditParam bizCrmBusinessFollowRecordEditParam) {
        bizCrmBusinessFollowRecordService.edit(bizCrmBusinessFollowRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除商机跟进记录
     *
     * @author wsx
     * @date  2025/02/22 19:23
     */
    @Operation(summary = "删除商机跟进记录")
    @CommonLog("删除商机跟进记录")
    @SaCheckPermission("/crm/crmbusinessfollowrecord/delete")
    @PostMapping("/crm/crmbusinessfollowrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizCrmBusinessFollowRecordIdParam> bizCrmBusinessFollowRecordIdParamList) {
        bizCrmBusinessFollowRecordService.delete(bizCrmBusinessFollowRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取商机跟进记录详情
     *
     * @author wsx
     * @date  2025/02/22 19:23
     */
    @Operation(summary = "获取商机跟进记录详情")
    @SaCheckPermission("/crm/crmbusinessfollowrecord/detail")
    @GetMapping("/crm/crmbusinessfollowrecord/detail")
    public CommonResult<BizCrmBusinessFollowRecord> detail(@Valid BizCrmBusinessFollowRecordIdParam bizCrmBusinessFollowRecordIdParam) {
        return CommonResult.data(bizCrmBusinessFollowRecordService.detail(bizCrmBusinessFollowRecordIdParam));
    }

}
