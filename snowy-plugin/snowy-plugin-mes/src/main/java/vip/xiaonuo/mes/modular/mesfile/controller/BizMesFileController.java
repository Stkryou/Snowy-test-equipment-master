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
package vip.xiaonuo.mes.modular.mesfile.controller;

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
import vip.xiaonuo.mes.modular.mesfile.entity.BizMesFile;
import vip.xiaonuo.mes.modular.mesfile.param.BizMesFileAddParam;
import vip.xiaonuo.mes.modular.mesfile.param.BizMesFileEditParam;
import vip.xiaonuo.mes.modular.mesfile.param.BizMesFileIdParam;
import vip.xiaonuo.mes.modular.mesfile.param.BizMesFilePageParam;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import vip.xiaonuo.mes.modular.mesfile.service.BizMesFileService;

import java.util.List;

/**
 * mes文件控制器
 *
 * @author wsx
 * @date  2024/12/28 13:49
 */
@Tag(name = "mes文件控制器")
@RestController
@Validated
public class BizMesFileController {

    @Resource
    private BizMesFileService bizMesFileService;

    /**
     * 获取mes文件分页
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "获取mes文件分页")
    @SaCheckPermission("/mes/mesfile/page")
    @GetMapping("/mes/mesfile/page")
    public CommonResult<Page<BizMesFile>> page(BizMesFilePageParam bizMesFilePageParam) {
        return CommonResult.data(bizMesFileService.page(bizMesFilePageParam));
    }

    /**
     * 添加mes文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "添加mes文件")
    @CommonLog("添加mes文件")
    @SaCheckPermission("/mes/mesfile/add")
    @PostMapping("/mes/mesfile/add")
    public CommonResult<String> add(@RequestBody @Valid BizMesFileAddParam bizMesFileAddParam) {
        bizMesFileService.add(bizMesFileAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑mes文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "编辑mes文件")
    @CommonLog("编辑mes文件")
    @SaCheckPermission("/mes/mesfile/edit")
    @PostMapping("/mes/mesfile/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizMesFileEditParam bizMesFileEditParam) {
        bizMesFileService.edit(bizMesFileEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除mes文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "删除mes文件")
    @CommonLog("删除mes文件")
    @SaCheckPermission("/mes/mesfile/delete")
    @PostMapping("/mes/mesfile/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizMesFileIdParam> bizMesFileIdParamList) {
        bizMesFileService.delete(bizMesFileIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取mes文件详情
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "获取mes文件详情")
    @SaCheckPermission("/mes/mesfile/detail")
    @GetMapping("/mes/mesfile/detail")
    public CommonResult<BizMesFile> detail(@Valid BizMesFileIdParam equipmentEquipmentFileIdParam) {
        return CommonResult.data(bizMesFileService.detail(equipmentEquipmentFileIdParam));
    }

}
