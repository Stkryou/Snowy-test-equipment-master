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
package vip.xiaonuo.biz.modular.jzprocessflowdetail.controller;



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
import vip.xiaonuo.biz.modular.jzprocessflowdetail.entity.JzProcessFlowDetail;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.param.JzProcessFlowDetailParam;
import vip.xiaonuo.biz.modular.jzprocessflowdetail.service.JzProcessFlowDetailService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.List;

/**
 * 工艺流程明细表控制器
 *
 * @author y.j
 * @date 2023-05-09 15:54:45
 */
@Tag(name = "工艺流程明细表模块")
@RestController
public class JzProcessFlowDetailController {

    @Resource
    private JzProcessFlowDetailService jzProcessFlowDetailService;

    /**
     * 查询工艺流程明细表
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */
    @Operation(summary = "工艺流程明细表分页查询")
    @GetMapping("/jzProcessFlowDetail/page")
    @SaCheckPermission("/jzProcessFlowDetail/page")
    public CommonResult<Page<JzProcessFlowDetail>> page(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        return CommonResult.data(jzProcessFlowDetailService.page(jzProcessFlowDetailParam));
    }

    /**
     * 添加工艺流程明细表
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */

    @PostMapping("/jzProcessFlowDetail/add")
    @Operation(summary = "工艺流程明细表增加")
    @SaCheckPermission("/jzProcessFlowDetail/add")
    public CommonResult<String> add(@RequestBody JzProcessFlowDetailParam jzProcessFlowDetailParam) {
            jzProcessFlowDetailService.add(jzProcessFlowDetailParam);
        return CommonResult.ok();
    }

    /**
     * 删除工艺流程明细表，可批量删除
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */

    @PostMapping("/jzProcessFlowDetail/delete")
    @Operation(summary = "工艺流程明细表删除")
    @SaCheckPermission("/jzProcessFlowDetail/delete")
    public CommonResult<String> delete(@RequestBody List<JzProcessFlowDetailParam> jzProcessFlowDetailParamList) {
            jzProcessFlowDetailService.delete(jzProcessFlowDetailParamList);
        return CommonResult.ok();
    }

    /**
     * 编辑工艺流程明细表
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */

    @PostMapping("/jzProcessFlowDetail/edit")
    @Operation(summary = "工艺流程明细表编辑")
    @SaCheckPermission("/jzProcessFlowDetail/edit")
    public CommonResult<String> edit(@RequestBody JzProcessFlowDetailParam jzProcessFlowDetailParam) {
            jzProcessFlowDetailService.edit(jzProcessFlowDetailParam);
        return CommonResult.ok();
    }

    /**
     * 查看工艺流程明细表
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */

    @GetMapping("/jzProcessFlowDetail/detail")
    @Operation(summary = "工艺流程明细表查看")
    @SaCheckPermission("/jzProcessFlowDetail/detail")
    public CommonResult<JzProcessFlowDetail> detail( JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        return CommonResult.data(jzProcessFlowDetailService.detail(jzProcessFlowDetailParam));
    }

    /**
     * 工艺流程明细表列表
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */

    @Operation(summary = "工艺流程明细表列表")
    @GetMapping("/jzProcessFlowDetail/list")
    @SaCheckPermission("/jzProcessFlowDetail/list")
    public CommonResult<List<JzProcessFlowDetail>> list(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
        return CommonResult.data(jzProcessFlowDetailService.list(jzProcessFlowDetailParam));
    }

    /**
     * 导出系统用户
     *
     * @author y.j
     * @date 2023-05-09 15:54:45
     */

//    @Operation(summary = "工艺流程明细表导出")
//    @GetMapping("/jzProcessFlowDetail/export")
//    @SaCheckPermission("/jzProcessFlowDetail/export")
//    public void export(JzProcessFlowDetailParam jzProcessFlowDetailParam) {
//        jzProcessFlowDetailService.export(jzProcessFlowDetailParam);
//    }

}
