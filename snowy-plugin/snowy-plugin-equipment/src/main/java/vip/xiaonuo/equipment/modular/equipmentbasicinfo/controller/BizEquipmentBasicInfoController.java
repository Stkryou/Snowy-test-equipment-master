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
package vip.xiaonuo.equipment.modular.equipmentbasicinfo.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoAddParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoEditParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoIdParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoPageParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.service.BizEquipmentBasicInfoService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.io.IOException;
import java.util.List;

/**
 * 设备信息控制器
 *
 * @author wsx
 * @date  2024/12/27 14:12
 */
@Tag(name = "设备信息控制器")
@RestController
@Validated
public class BizEquipmentBasicInfoController {

    @Resource
    private BizEquipmentBasicInfoService equipmentEquipmentBasicInfoService;

    /**
     * 获取设备信息分页
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    @Operation(summary = "获取设备信息分页")
    @SaCheckPermission("/equipment/equipmentbasicinfo/page")
    @GetMapping("/equipment/equipmentbasicinfo/page")
    public CommonResult<Page<BizEquipmentBasicInfo>> page(BizEquipmentBasicInfoPageParam equipmentEquipmentBasicInfoPageParam) {
        return CommonResult.data(equipmentEquipmentBasicInfoService.page(equipmentEquipmentBasicInfoPageParam));
    }

    /**
     * 添加设备信息
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    @Operation(summary = "添加设备信息")
    @CommonLog("添加设备信息")
    @SaCheckPermission("/equipment/equipmentbasicinfo/add")
    @PostMapping("/equipment/equipmentbasicinfo/add")
    public CommonResult<String> add(@RequestBody @Valid BizEquipmentBasicInfoAddParam equipmentEquipmentBasicInfoAddParam) {
        equipmentEquipmentBasicInfoService.add(equipmentEquipmentBasicInfoAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑设备信息
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    @Operation(summary = "编辑设备信息")
    @CommonLog("编辑设备信息")
    @SaCheckPermission("/equipment/equipmentbasicinfo/edit")
    @PostMapping("/equipment/equipmentbasicinfo/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizEquipmentBasicInfoEditParam equipmentEquipmentBasicInfoEditParam) {
        equipmentEquipmentBasicInfoService.edit(equipmentEquipmentBasicInfoEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除设备信息
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    @Operation(summary = "删除设备信息")
    @CommonLog("删除设备信息")
    @SaCheckPermission("/equipment/equipmentbasicinfo/delete")
    @PostMapping("/equipment/equipmentbasicinfo/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizEquipmentBasicInfoIdParam> equipmentEquipmentBasicInfoIdParamList) {
        equipmentEquipmentBasicInfoService.delete(equipmentEquipmentBasicInfoIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取设备信息详情
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    @Operation(summary = "获取设备信息详情")
    @SaCheckPermission("/equipment/equipmentbasicinfo/detail")
    @GetMapping("/equipment/equipmentbasicinfo/detail")
    public CommonResult<BizEquipmentBasicInfo> detail(@Valid BizEquipmentBasicInfoIdParam equipmentEquipmentBasicInfoIdParam) {
        return CommonResult.data(equipmentEquipmentBasicInfoService.detail(equipmentEquipmentBasicInfoIdParam));
    }

    /**
     * 获取设备信息详情
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    @Operation(summary = "获取设备信息列表")
    @SaCheckPermission("/equipment/equipmentbasicinfo/list")
    @GetMapping("/equipment/equipmentbasicinfo/list")
    public CommonResult<List<BizEquipmentBasicInfo>> list() {
        return CommonResult.data(equipmentEquipmentBasicInfoService.list());
    }


    /**
     * 下载用户导入模板
     *
     * @author gouyu
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 15)
    @Operation(summary = "下载设备台账导入模版")
    @CommonLog("下载设备台账导入模版")
    @GetMapping(value = "/equipment/downloadImportEquipmentTemplate", produces = MediaType.APPLICATION_OCTET_STREAM_VALUE)
    public void downloadImportEquipmentTemplate(HttpServletResponse response) throws IOException {
        equipmentEquipmentBasicInfoService.downloadImportEquipmentTemplate(response);
    }

    /**
     * 用户导入
     *
     * @author xuyuxiang
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 16)
    @Operation(summary = "设备台账导入")
    @CommonLog("设备台账导入")
    @PostMapping("/equipment/import")
    public CommonResult<JSONObject> importEquipment(@RequestPart("file") MultipartFile file) {
        return CommonResult.data(equipmentEquipmentBasicInfoService.importEquipment(file));
    }

    /**
     * 根据设备条码获取设备信息
     */
    @GetMapping("/equipment/getEquipmentByBillCode")
    public CommonResult<BizEquipmentBasicInfo> getEquipmentByBillCode(String billCode, String doMain){

        return CommonResult.data(equipmentEquipmentBasicInfoService.getEquipmentByBillCode(billCode, doMain));
    }

    @PostMapping("/equipment/pushEquipmentData")
    public void pushEquipmentData(@RequestBody @Valid BizEquipmentBasicInfo basicInfo){
        equipmentEquipmentBasicInfoService.pushEquipmentData(basicInfo);
    }


}
