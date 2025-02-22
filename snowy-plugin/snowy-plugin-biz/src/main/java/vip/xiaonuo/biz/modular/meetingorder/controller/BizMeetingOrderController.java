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
package vip.xiaonuo.biz.modular.meetingorder.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.meetingorder.param.*;
import vip.xiaonuo.biz.modular.meetingorder.vo.BizMeetingRoomOrderVO;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.meetingorder.entity.BizMeetingOrder;
import vip.xiaonuo.biz.modular.meetingorder.service.BizMeetingOrderService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 会议预约管理控制器
 *
 * @author wsx
 * @date  2025/02/14 14:41
 */
@Tag(name = "会议预约管理控制器")
@RestController
@Validated
public class BizMeetingOrderController {

    @Resource
    private BizMeetingOrderService bizMeetingOrderService;

    /**
     * 获取会议预约管理分页
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "获取会议预约管理分页")
    @SaCheckPermission("/biz/meetingorder/page")
    @GetMapping("/biz/meetingorder/page")
    public CommonResult<Page<BizMeetingOrder>> page(BizMeetingOrderPageParam bizMeetingOrderPageParam) {
        return CommonResult.data(bizMeetingOrderService.page(bizMeetingOrderPageParam));
    }

    /**
     * 添加会议预约分页管理
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "获取会议预约管理分页")
    @SaCheckPermission("/biz/meetingorder/orderPage")
    @GetMapping("/biz/meetingorder/orderPage")
    public CommonResult<Page<BizMeetingRoomOrderVO>> orderPage(BizMeetingRoomOrderPageParam bizMeetingOrderPageParam) {
        return CommonResult.data(bizMeetingOrderService.orderPage(bizMeetingOrderPageParam));
    }


    /**
     * 添加会议预约管理
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "添加会议预约管理")
    @CommonLog("添加会议预约管理")
    @SaCheckPermission("/biz/meetingorder/add")
    @PostMapping("/biz/meetingorder/add")
    public CommonResult<String> add(@RequestBody @Valid BizMeetingOrderAddParam bizMeetingOrderAddParam) {
        bizMeetingOrderService.add(bizMeetingOrderAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑会议预约管理
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "编辑会议预约管理")
    @CommonLog("编辑会议预约管理")
    @SaCheckPermission("/biz/meetingorder/edit")
    @PostMapping("/biz/meetingorder/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizMeetingOrderEditParam bizMeetingOrderEditParam) {
        bizMeetingOrderService.edit(bizMeetingOrderEditParam);
        return CommonResult.ok();
    }

    /**
     * 取消会议
     *
     */
    @Operation(summary = "取消会议")
    @CommonLog("取消会议")
    @SaCheckPermission("/biz/meetingorder/cancel")
    @GetMapping("/biz/meetingorder/cancel")
    public CommonResult<String> cancel(@Valid BizMeetingOrderIdParam bizMeetingOrderIdParam){
        bizMeetingOrderService.cancel(bizMeetingOrderIdParam);
        return CommonResult.ok();
    }

    /**
     * 删除会议预约管理
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "删除会议预约管理")
    @CommonLog("删除会议预约管理")
    @SaCheckPermission("/biz/meetingorder/delete")
    @PostMapping("/biz/meetingorder/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizMeetingOrderIdParam> bizMeetingOrderIdParamList) {
        bizMeetingOrderService.delete(bizMeetingOrderIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取会议预约管理详情
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "获取会议预约管理详情")
    @SaCheckPermission("/biz/meetingorder/detail")
    @GetMapping("/biz/meetingorder/detail")
    public CommonResult<BizMeetingOrder> detail(@Valid BizMeetingOrderIdParam bizMeetingOrderIdParam) {
        return CommonResult.data(bizMeetingOrderService.detail(bizMeetingOrderIdParam));
    }

    /**
     * 获取会议预约管理列表
     *
     * @author wsx
     * @date  2025/02/14 14:41
     */
    @Operation(summary = "获取会议预约管理列表")
    @SaCheckPermission("/biz/meetingorder/list")
    @GetMapping("/biz/meetingorder/list")
    public CommonResult<List<BizMeetingOrder>> list(BizMeetingOrderListParam bizMeetingOrderListParam) {
        return CommonResult.data(bizMeetingOrderService.list(bizMeetingOrderListParam));
    }

    /**
     * 获取我的会议列表
     *
     * @author yong
     * @date  2025/02/21 14:41
     */
    @Operation(summary = "获取我的会议列表")
    @SaCheckPermission("/biz/meetingorder/getList")
    @GetMapping("/biz/meetingorder/getList")
    public CommonResult<Page<BizMeetingRoomOrderVO>> getMyMeetingOrderList(BizMeetingOrderPageParam bizMeetingOrderPageParam) {
        return CommonResult.data(bizMeetingOrderService.getMyMeetingOrderList(bizMeetingOrderPageParam));
    }
}
