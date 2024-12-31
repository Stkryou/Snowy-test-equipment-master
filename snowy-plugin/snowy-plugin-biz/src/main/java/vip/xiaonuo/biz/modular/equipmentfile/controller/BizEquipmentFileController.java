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
package vip.xiaonuo.biz.modular.equipmentfile.controller;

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
import vip.xiaonuo.biz.modular.equipmentfile.entity.BizEquipmentFile;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFileAddParam;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFileEditParam;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFileIdParam;
import vip.xiaonuo.biz.modular.equipmentfile.param.BizEquipmentFilePageParam;
import vip.xiaonuo.biz.modular.equipmentfile.service.BizEquipmentFileService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 设备文件控制器
 *
 * @author wsx
 * @date  2024/12/28 13:49
 */
@Tag(name = "设备文件控制器")
@RestController
@Validated
public class BizEquipmentFileController {

    @Resource
    private BizEquipmentFileService bizEquipmentFileService;

    /**
     * 获取设备文件分页
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "获取设备文件分页")
    @SaCheckPermission("/biz/equipmentfile/page")
    @GetMapping("/biz/equipmentfile/page")
    public CommonResult<Page<BizEquipmentFile>> page(BizEquipmentFilePageParam bizEquipmentFilePageParam) {
        return CommonResult.data(bizEquipmentFileService.page(bizEquipmentFilePageParam));
    }

    /**
     * 添加设备文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "添加设备文件")
    @CommonLog("添加设备文件")
    @SaCheckPermission("/biz/equipmentfile/add")
    @PostMapping("/biz/equipmentfile/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentFileAddParam bizEquipmentFileAddParam) {
        bizEquipmentFileService.add(bizEquipmentFileAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "编辑设备文件")
    @CommonLog("编辑设备文件")
    @SaCheckPermission("/biz/equipmentfile/edit")
    @PostMapping("/biz/equipmentfile/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentFileEditParam bizEquipmentFileEditParam) {
        bizEquipmentFileService.edit(bizEquipmentFileEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备文件
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "删除设备文件")
    @CommonLog("删除设备文件")
    @SaCheckPermission("/biz/equipmentfile/delete")
    @PostMapping("/biz/equipmentfile/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentFileIdParam> bizEquipmentFileIdParamList) {
        bizEquipmentFileService.delete(bizEquipmentFileIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备文件详情
     *
     * @author wsx
     * @date  2024/12/28 13:49
     */
    @Operation(summary = "获取设备文件详情")
    @SaCheckPermission("/biz/equipmentfile/detail")
    @GetMapping("/biz/equipmentfile/detail")
    public CommonResult<BizEquipmentFile> detail(@Valid BizEquipmentFileIdParam bizEquipmentFileIdParam) {
        return CommonResult.data(bizEquipmentFileService.detail(bizEquipmentFileIdParam));
    }

}
