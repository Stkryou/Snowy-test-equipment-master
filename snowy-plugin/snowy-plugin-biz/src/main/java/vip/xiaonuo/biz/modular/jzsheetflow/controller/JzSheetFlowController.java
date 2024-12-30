package vip.xiaonuo.biz.modular.jzsheetflow.controller;


import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import vip.xiaonuo.biz.modular.jzsheetflow.entity.JzSheetFlow;
import vip.xiaonuo.biz.modular.jzsheetflow.param.JzSheetFlowParam;
import vip.xiaonuo.biz.modular.jzsheetflow.service.JzSheetFlowService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;

/**
 * 流水号生成控制器
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
 */
@Tag(name = "流水号生成模块")
@RestController
public class JzSheetFlowController {

    @Resource
    private JzSheetFlowService jzSheetFlowService;

    /**
     * 查询流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
    @Operation(summary = "流水号生成分页查询")
    @GetMapping("/jzSheetFlow/page")
    @SaCheckPermission("/jzSheetFlow/page")
    public CommonResult<Page<JzSheetFlow>> page(JzSheetFlowParam jzSheetFlowParam) {
        return CommonResult.data(jzSheetFlowService.page(jzSheetFlowParam));
    }

    /**
     * 添加流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
    @PostMapping("/jzSheetFlow/add")
    @Operation(summary = "流水号生成增加")
    @SaCheckPermission("/jzSheetFlow/add")
    public CommonResult<String> add(@RequestBody JzSheetFlowParam jzSheetFlowParam) {
            jzSheetFlowService.add(jzSheetFlowParam);
        return CommonResult.ok();
    }

    /**
     * 删除流水号生成，可批量删除
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
    @PostMapping("/jzSheetFlow/delete")
    @Operation(summary = "流水号生成删除")
    @SaCheckPermission("/jzSheetFlow/delete")
    public CommonResult<String> delete(@RequestBody List<JzSheetFlowParam> jzSheetFlowParamList) {
            jzSheetFlowService.delete(jzSheetFlowParamList);
        return CommonResult.ok();
    }

    /**
     * 编辑流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
    @PostMapping("/jzSheetFlow/edit")
    @Operation(summary = "流水号生成编辑")
    @SaCheckPermission("/jzSheetFlow/edit")
    public CommonResult<String> edit(@RequestBody JzSheetFlowParam jzSheetFlowParam) {
            jzSheetFlowService.edit(jzSheetFlowParam);
        return CommonResult.ok();
    }

    /**
     * 查看流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
    @GetMapping("/jzSheetFlow/detail")
    @Operation(summary = "流水号生成查看")
    @SaCheckPermission("/jzSheetFlow/detail")
    public CommonResult<JzSheetFlow> detail(JzSheetFlowParam jzSheetFlowParam) {
        return CommonResult.data(jzSheetFlowService.detail(jzSheetFlowParam));
    }

    /**
     * 流水号生成列表
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
    @Operation(summary = "流水号生成列表")
    @GetMapping("/jzSheetFlow/list")
    @SaCheckPermission("/jzSheetFlow/list")
    public CommonResult<List<JzSheetFlow>> list(JzSheetFlowParam jzSheetFlowParam) {
        return CommonResult.data(jzSheetFlowService.list(jzSheetFlowParam));
    }

    /**
     * 导出系统用户
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
   
//    @Operation(summary = "流水号生成导出")
//    @GetMapping("/jzSheetFlow/export")
//    @SaCheckPermission("/jzSheetFlow/export")
//    public void export(JzSheetFlowParam jzSheetFlowParam) {
//        jzSheetFlowService.export(jzSheetFlowParam);
//    }

}
