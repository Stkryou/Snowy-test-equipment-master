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
package vip.xiaonuo.biz.modular.traininguserrecord.controller;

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
import vip.xiaonuo.biz.modular.traininguserrecord.entity.BizTrainingUserRecord;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordAddParam;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordEditParam;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordIdParam;
import vip.xiaonuo.biz.modular.traininguserrecord.param.BizTrainingUserRecordPageParam;
import vip.xiaonuo.biz.modular.traininguserrecord.service.BizTrainingUserRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 用户培训记录控制器
 *
 * @author wsx
 * @date  2025/08/28 17:46
 */
@Tag(name = "用户培训记录控制器")
@RestController
@Validated
public class BizTrainingUserRecordController {

    @Resource
    private BizTrainingUserRecordService bizTrainingUserRecordService;

    /**
     * 获取用户培训记录分页
     *
     * @author wsx
     * @date  2025/08/28 17:46
     */
    @Operation(summary = "获取用户培训记录分页")
    @SaCheckPermission("/biz/traininguserrecord/page")
    @GetMapping("/biz/traininguserrecord/page")
    public CommonResult<Page<BizTrainingUserRecord>> page(BizTrainingUserRecordPageParam bizTrainingUserRecordPageParam) {
        return CommonResult.data(bizTrainingUserRecordService.page(bizTrainingUserRecordPageParam));
    }

    /**
     * 添加用户培训记录
     *
     * @author wsx
     * @date  2025/08/28 17:46
     */
    @Operation(summary = "添加用户培训记录")
    @CommonLog("添加用户培训记录")
    @SaCheckPermission("/biz/traininguserrecord/add")
    @PostMapping("/biz/traininguserrecord/add")
    public CommonResult<String> add(@RequestBody @Valid BizTrainingUserRecordAddParam bizTrainingUserRecordAddParam) {
        bizTrainingUserRecordService.add(bizTrainingUserRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑用户培训记录
     *
     * @author wsx
     * @date  2025/08/28 17:46
     */
    @Operation(summary = "编辑用户培训记录")
    @CommonLog("编辑用户培训记录")
    @SaCheckPermission("/biz/traininguserrecord/edit")
    @PostMapping("/biz/traininguserrecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizTrainingUserRecordEditParam bizTrainingUserRecordEditParam) {
        bizTrainingUserRecordService.edit(bizTrainingUserRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除用户培训记录
     *
     * @author wsx
     * @date  2025/08/28 17:46
     */
    @Operation(summary = "删除用户培训记录")
    @CommonLog("删除用户培训记录")
    @SaCheckPermission("/biz/traininguserrecord/delete")
    @PostMapping("/biz/traininguserrecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizTrainingUserRecordIdParam> bizTrainingUserRecordIdParamList) {
        bizTrainingUserRecordService.delete(bizTrainingUserRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取用户培训记录详情
     *
     * @author wsx
     * @date  2025/08/28 17:46
     */
    @Operation(summary = "获取用户培训记录详情")
    @SaCheckPermission("/biz/traininguserrecord/detail")
    @GetMapping("/biz/traininguserrecord/detail")
    public CommonResult<BizTrainingUserRecord> detail(@Valid BizTrainingUserRecordIdParam bizTrainingUserRecordIdParam) {
        return CommonResult.data(bizTrainingUserRecordService.detail(bizTrainingUserRecordIdParam));
    }

}
