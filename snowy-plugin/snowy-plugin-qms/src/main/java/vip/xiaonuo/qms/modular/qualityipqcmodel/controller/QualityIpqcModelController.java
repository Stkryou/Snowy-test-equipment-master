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
package vip.xiaonuo.qms.modular.qualityipqcmodel.controller;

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
import vip.xiaonuo.qms.modular.qualityipqcmodel.entity.QualityIpqcModel;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelAddParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelEditParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelIdParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.param.QualityIpqcModelPageParam;
import vip.xiaonuo.qms.modular.qualityipqcmodel.service.QualityIpqcModelService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 质检IPQC模版表控制器
 *
 * @author zhangp
 * @date  2025/05/24 10:00
 */
@Tag(name = "质检IPQC模版表控制器")
@RestController
@Validated
public class QualityIpqcModelController {

    @Resource
    private QualityIpqcModelService qualityIpqcModelService;

    /**
     * 获取质检IPQC模版表分页
     *
     * @author zhangp
     * @date  2025/05/24 10:00
     */
    @Operation(summary = "获取质检IPQC模版表分页")
    @SaCheckPermission("/qms/qualityipqcmodel/page")
    @GetMapping("/qms/qualityipqcmodel/page")
    public CommonResult<Page<QualityIpqcModel>> page(QualityIpqcModelPageParam qualityIpqcModelPageParam) {
        return CommonResult.data(qualityIpqcModelService.page(qualityIpqcModelPageParam));
    }

    /**
     * 添加质检IPQC模版表
     *
     * @author zhangp
     * @date  2025/05/24 10:00
     */
    @Operation(summary = "添加质检IPQC模版表")
    @CommonLog("添加质检IPQC模版表")
    @SaCheckPermission("/qms/qualityipqcmodel/add")
    @PostMapping("/qms/qualityipqcmodel/add")
    public CommonResult<String> add(@RequestBody @Valid QualityIpqcModelAddParam qualityIpqcModelAddParam) {
        qualityIpqcModelService.add(qualityIpqcModelAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑质检IPQC模版表
     *
     * @author zhangp
     * @date  2025/05/24 10:00
     */
    @Operation(summary = "编辑质检IPQC模版表")
    @CommonLog("编辑质检IPQC模版表")
    @SaCheckPermission("/qms/qualityipqcmodel/edit")
    @PostMapping("/qms/qualityipqcmodel/edit")
    public CommonResult<String> edit(@RequestBody @Valid QualityIpqcModelEditParam qualityIpqcModelEditParam) {
        qualityIpqcModelService.edit(qualityIpqcModelEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除质检IPQC模版表
     *
     * @author zhangp
     * @date  2025/05/24 10:00
     */
    @Operation(summary = "删除质检IPQC模版表")
    @CommonLog("删除质检IPQC模版表")
    @SaCheckPermission("/qms/qualityipqcmodel/delete")
    @PostMapping("/qms/qualityipqcmodel/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                               List<QualityIpqcModelIdParam> qualityIpqcModelIdParamList) {
        qualityIpqcModelService.delete(qualityIpqcModelIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取质检IPQC模版表详情
     *
     * @author zhangp
     * @date  2025/05/24 10:00
     */
    @Operation(summary = "获取质检IPQC模版表详情")
    @SaCheckPermission("/qms/qualityipqcmodel/detail")
    @GetMapping("/qms/qualityipqcmodel/detail")
    public CommonResult<QualityIpqcModel> detail(@Valid QualityIpqcModelIdParam qualityIpqcModelIdParam) {
        return CommonResult.data(qualityIpqcModelService.detail(qualityIpqcModelIdParam));
    }

    /**
     * 获取模版列表
     */
    @Operation(summary = "获取质检IPQC模版表列表")
    @SaCheckPermission("/qms/qualityipqcmodel/list")
    @GetMapping("/qms/qualityipqcmodel/list")
    public CommonResult<List<QualityIpqcModel>> getModelList(){
        return CommonResult.data(qualityIpqcModelService.getModelList());
    }

}
