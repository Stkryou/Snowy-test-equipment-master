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
package vip.xiaonuo.biz.modular.jzprocess.controller;



import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import vip.xiaonuo.biz.modular.jzprocess.entity.JzProcess;
import vip.xiaonuo.biz.modular.jzprocess.param.JzProcessParam;
import vip.xiaonuo.biz.modular.jzprocess.service.JzProcessService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;


/**
 * 工序表控制器
 *
 * @author y.j
 * @date 2023-04-18 11:58:16
 */
@Tag(name = "工序表模块")
@RestController
public class JzProcessController {

    @Resource
    private JzProcessService jzProcessService;

    /**
     * 查询工序表
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */

    @ApiOperationSupport(order = 1)
    @GetMapping("/jzProcess/page")
    @Operation(summary = "工序表分页")
    @SaCheckPermission("/jzProcess/page")
    public CommonResult<Page<JzProcess>> page(JzProcessParam jzProcessParam) {
        return CommonResult.data(jzProcessService.page(jzProcessParam));
    }

    /**
     * 添加工序表
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
    @PostMapping("/jzProcess/add")
    @Operation(summary = "工序表增加")
    @SaCheckPermission("/jzProcess/add")
    public CommonResult<String> add(@RequestBody @Validated JzProcessParam jzProcessParam) {
            jzProcessService.add(jzProcessParam);
        return CommonResult.ok();
    }

    /**
     * 删除工序表，可批量删除
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
    @PostMapping("/jzProcess/delete")
    @Operation(summary = "工序表删除")
    @SaCheckPermission("/jzProcess/delete")
    public CommonResult<String> delete(@RequestBody @Validated List<JzProcessParam> jzProcessParamList) {
            jzProcessService.delete(jzProcessParamList);
        return CommonResult.ok();
    }

    /**
     * 编辑工序表
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
    @PostMapping("/jzProcess/edit")
    @Operation(summary = "工序表编辑")
    @SaCheckPermission("/jzProcess/edit")
    public CommonResult<String> edit(@RequestBody @Validated JzProcessParam jzProcessParam) {
            jzProcessService.edit(jzProcessParam);
        return CommonResult.ok();
    }

    /**
     * 查看工序表
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
    @GetMapping("/jzProcess/detail")
    @Operation(summary = "工序表查看")
    @SaCheckPermission("/jzProcess/edit")
    public CommonResult<JzProcess> detail(JzProcessParam jzProcessParam) {
        return CommonResult.data(jzProcessService.detail(jzProcessParam));
    }

    /**
     * 工序表列表
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
    @Operation(summary = "工序表列表")
    @GetMapping("/jzProcess/list")
    @SaCheckPermission("/jzProcess/list")
    public CommonResult<List<JzProcess>> list(JzProcessParam jzProcessParam) {
        return CommonResult.data(jzProcessService.list(jzProcessParam));
    }

    /**
     * 导出系统用户
     *
     * @author y.j
     * @date 2023-04-18 11:58:16
     */
//    @Operation(summary  = "工序表导出")
//    @GetMapping("/jzProcess/export")
//    @SaCheckPermission("/jzProcess/list")
//    public void export(JzProcessParam jzProcessParam) {
//        jzProcessService.export(jzProcessParam);
//    }

}
