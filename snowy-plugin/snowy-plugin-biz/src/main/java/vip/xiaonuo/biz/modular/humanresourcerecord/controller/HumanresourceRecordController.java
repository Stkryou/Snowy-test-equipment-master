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
package vip.xiaonuo.biz.modular.humanresourcerecord.controller;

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
import vip.xiaonuo.biz.modular.humanresourcerecord.entity.HumanresourceRecord;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordAddParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordEditParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordIdParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordPageParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.service.HumanresourceRecordService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * 人事管理_人事档案控制器
 *
 * @author zhangp
 * @date  2025/05/06 14:25
 */
@Tag(name = "人事管理_人事档案控制器")
@RestController
@Validated
public class HumanresourceRecordController {

    @Resource
    private HumanresourceRecordService humanresourceRecordService;

    /**
     * 获取人事管理_人事档案分页
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    @Operation(summary = "获取人事管理_人事档案分页")
    @SaCheckPermission("/biz/humanresourcerecord/page")
    @GetMapping("/biz/humanresourcerecord/page")
    public CommonResult<Page<HumanresourceRecord>> page(HumanresourceRecordPageParam humanresourceRecordPageParam) {
        return CommonResult.data(humanresourceRecordService.page(humanresourceRecordPageParam));
    }

    /**
     * 添加人事管理_人事档案
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    @Operation(summary = "添加人事管理_人事档案")
    @CommonLog("添加人事管理_人事档案")
    @SaCheckPermission("/biz/humanresourcerecord/add")
    @PostMapping("/biz/humanresourcerecord/add")
    public CommonResult<String> add(@RequestBody @Valid HumanresourceRecordAddParam humanresourceRecordAddParam) {
        humanresourceRecordService.add(humanresourceRecordAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑人事管理_人事档案
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    @Operation(summary = "编辑人事管理_人事档案")
    @CommonLog("编辑人事管理_人事档案")
    @SaCheckPermission("/biz/humanresourcerecord/edit")
    @PostMapping("/biz/humanresourcerecord/edit")
    public CommonResult<String> edit(@RequestBody @Valid HumanresourceRecordEditParam humanresourceRecordEditParam) {
        humanresourceRecordService.edit(humanresourceRecordEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除人事管理_人事档案
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    @Operation(summary = "删除人事管理_人事档案")
    @CommonLog("删除人事管理_人事档案")
    @SaCheckPermission("/biz/humanresourcerecord/delete")
    @PostMapping("/biz/humanresourcerecord/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<HumanresourceRecordIdParam> humanresourceRecordIdParamList) {
        humanresourceRecordService.delete(humanresourceRecordIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取人事管理_人事档案详情
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    @Operation(summary = "获取人事管理_人事档案详情")
    @SaCheckPermission("/biz/humanresourcerecord/detail")
    @GetMapping("/biz/humanresourcerecord/detail")
    public CommonResult<HumanresourceRecord> detail(@Valid HumanresourceRecordIdParam humanresourceRecordIdParam) {
        return CommonResult.data(humanresourceRecordService.detail(humanresourceRecordIdParam));
    }

}
