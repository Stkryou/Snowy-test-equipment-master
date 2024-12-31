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
package vip.xiaonuo.flw.modular.agent.controller;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.flw.modular.agent.entity.FlwAgent;
import vip.xiaonuo.flw.modular.agent.param.*;
import vip.xiaonuo.flw.modular.agent.result.FlwAgentUserResult;
import vip.xiaonuo.flw.modular.agent.service.FlwAgentService;
import vip.xiaonuo.flw.modular.model.entity.FlwModel;

import javax.validation.Valid;
import java.util.List;

/**
 * 流程委托控制器
 *
 * @author yubaoshan
 * @date  2024/07/26 22:26
 */
@Tag(name = "流程委托控制器")
@RestController
@Validated
public class FlwAgentController {

    @Resource
    private FlwAgentService flwAgentService;

    /**
     * 获取流程委托分页
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 1)
    @Operation(summary = "获取流程委托分页")
    @GetMapping("/flw/agent/page")
    public CommonResult<Page<FlwAgent>> page(FlwAgentPageParam flwAgentPageParam) {
        return CommonResult.data(flwAgentService.page(flwAgentPageParam));
    }

    /**
     * 获取流程被委托分页
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 2)
    @Operation(summary = "获取流程被委托分页")
    @GetMapping("/flw/agent/agentPage")
    public CommonResult<Page<FlwAgent>> agentPage(FlwAgentPageParam flwAgentPageParam) {
        return CommonResult.data(flwAgentService.agentPage(flwAgentPageParam));
    }

    /**
     * 添加流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 3)
    @Operation(summary = "添加流程委托")
    @CommonLog("添加流程委托")
    @PostMapping("/flw/agent/add")
    public CommonResult<String> add(@RequestBody @Valid FlwAgentAddParam flwAgentAddParam) {
        flwAgentService.add(flwAgentAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 4)
    @Operation(summary = "编辑流程委托")
    @CommonLog("编辑流程委托")
    @PostMapping("/flw/agent/edit")
    public CommonResult<String> edit(@RequestBody @Valid FlwAgentEditParam flwAgentEditParam) {
        flwAgentService.edit(flwAgentEditParam);
        return CommonResult.ok();
    }

    /**
     * 结束流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 5)
    @Operation(summary = "结束流程委托")
    @CommonLog("结束流程委托")
    @PostMapping("/flw/agent/endAgent")
    public CommonResult<String> endAgent(@RequestBody @Valid FlwAgentIdParam flwAgentIdParam) {
        flwAgentService.endAgent(flwAgentIdParam);
        return CommonResult.ok();
    }

    /**
     * 删除流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 6)
    @Operation(summary = "删除流程委托")
    @CommonLog("删除流程委托")
    @PostMapping("/flw/agent/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<FlwAgentIdParam> flwAgentIdParamList) {
        flwAgentService.delete(flwAgentIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取流程委托详情
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 7)
    @Operation(summary = "获取流程委托详情")
    @GetMapping("/flw/agent/detail")
    public CommonResult<FlwAgent> detail(@Valid FlwAgentIdParam flwAgentIdParam) {
        return CommonResult.data(flwAgentService.detail(flwAgentIdParam));
    }

    /**
     * 获取组织树
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 8)
    @Operation(summary = "获取组织树")
    @GetMapping("/flw/agent/orgTree")
    public CommonResult<List<Tree<String>>> orgTree() {
        return CommonResult.data(flwAgentService.orgTree());
    }

    /**
     * 获取用户选择器
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 9)
    @Operation(summary = "获取用户选择器")
    @GetMapping("/flw/agent/userSelector")
    public CommonResult<Page<FlwAgentUserResult>> userSelector(FlwAgentUserSelectorParam flwAgentUserSelectorParam) {
        return CommonResult.data(flwAgentService.userSelector(flwAgentUserSelectorParam));
    }

    /**
     * 获取用户流程选择器
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    @ApiOperationSupport(order = 10)
    @Operation(summary = "获取用户流程选择器")
    @GetMapping("/flw/agent/userModelSelector")
    public CommonResult<Page<FlwModel>> userModelSelector(FlwAgentModelSelectorParam flwAgentModelSelectorParam) {
        return CommonResult.data(flwAgentService.userModelSelector(flwAgentModelSelectorParam));
    }
}
