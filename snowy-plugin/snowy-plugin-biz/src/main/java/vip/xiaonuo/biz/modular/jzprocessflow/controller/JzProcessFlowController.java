/*
Copyright [2020] [https://www.xiaonuo.vip]

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

  http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.

Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：

1.请不要删除和修改根目录下的LICENSE文件。
2.请不要删除和修改Snowy源码头部的版权声明。
3.请保留源码和相关描述文件的项目出处，作者声明等。
4.分发源码时候，请注明软件出处 https://gitee.com/xiaonuobase/snowy
5.在修改包名，模块名称，项目代码等时，请注明软件出处 https://gitee.com/xiaonuobase/snowy
6.若您的项目无法满足以上几点，可申请商业授权，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.jzprocessflow.controller;



import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.jzprocessflow.entity.JzProcessFlow;
import vip.xiaonuo.biz.modular.jzprocessflow.param.JzProcessFlowParam;
import vip.xiaonuo.biz.modular.jzprocessflow.service.JzProcessFlowService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;

/**
 * 工艺流程表控制器
 *
 * @author y.j
 * @date 2023-04-18 14:44:55
 */
@Tag(name = "工艺流程表模块")
@RestController
public class JzProcessFlowController {

    @Resource
    private JzProcessFlowService jzProcessFlowService;

    /**
     * 查询工艺流程表
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    @Operation(summary  = "工艺流程表分页查询")
    @GetMapping("/jzProcessFlow/page")
    @SaCheckPermission("/jzProcessFlow/page")
    public CommonResult<Page<JzProcessFlow>> page(JzProcessFlowParam jzProcessFlowParam) {
        return CommonResult.data(jzProcessFlowService.page(jzProcessFlowParam));
    }

    /**
     * 添加工艺流程表
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    @PostMapping("/jzProcessFlow/add")
    @Operation(summary = "工艺流程表增加")
    @SaCheckPermission("/jzProcessFlow/add")
    public CommonResult<String> add(@RequestBody JzProcessFlowParam jzProcessFlowParam) {
            jzProcessFlowService.add(jzProcessFlowParam);
        return CommonResult.ok();
    }

    /**
     * 删除工艺流程表，可批量删除
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    @PostMapping("/jzProcessFlow/delete")
    @Operation(summary = "工艺流程表删除")
    @SaCheckPermission("/jzProcessFlow/delete")
    public CommonResult<String> delete(@RequestBody  List<JzProcessFlowParam> jzProcessFlowParamList) {
            jzProcessFlowService.delete(jzProcessFlowParamList);
        return CommonResult.ok();
    }

    /**
     * 编辑工艺流程表
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    @PostMapping("/jzProcessFlow/edit")
    @Operation(summary = "工艺流程表编辑")
    @SaCheckPermission("/jzProcessFlow/edit")
    public CommonResult<String> edit(@RequestBody  JzProcessFlowParam jzProcessFlowParam) {
            jzProcessFlowService.edit(jzProcessFlowParam);
        return CommonResult.ok();
    }

    /**
     * 查看工艺流程表
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    @GetMapping("/jzProcessFlow/detail")
    @Operation(summary = "工艺流程表查看")
    @SaCheckPermission("/jzProcessFlow/detail")
    public CommonResult<JzProcessFlow> detail( JzProcessFlowParam jzProcessFlowParam) {
        return CommonResult.data(jzProcessFlowService.detail(jzProcessFlowParam));
    }

    /**
     * 工艺流程表列表
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
    @Operation(summary = "工艺流程表列表")
    @GetMapping("/jzProcessFlow/list")
    @SaCheckPermission("/jzProcessFlow/list")
    public CommonResult<List<JzProcessFlow>> list(JzProcessFlowParam jzProcessFlowParam) {
        return CommonResult.data(jzProcessFlowService.list(jzProcessFlowParam));
    }

    /**
     * 导出系统用户
     *
     * @author y.j
     * @date 2023-04-18 14:44:55
     */
//    @Operation(summary = "工艺流程表导出")
//    @GetMapping("/jzProcessFlow/export")
//    @SaCheckPermission("/jzProcessFlow/export")
//    public void export(JzProcessFlowParam jzProcessFlowParam) {
//        jzProcessFlowService.export(jzProcessFlowParam);
//    }

}
