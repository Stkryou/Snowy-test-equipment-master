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
package vip.xiaonuo.biz.modular.meetingroom.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.meetingroom.vo.BizMeetingRoomVO;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.meetingroom.entity.BizMeetingRoom;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomAddParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomEditParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomIdParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomPageParam;
import vip.xiaonuo.biz.modular.meetingroom.service.BizMeetingRoomService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import java.util.Map;

/**
 * 会议室管理控制器
 *
 * @author wsx
 * @date  2025/02/14 14:32
 */
@Tag(name = "会议室管理控制器")
@RestController
@Validated
public class BizMeetingRoomController {

    @Resource
    private BizMeetingRoomService bizMeetingRoomService;

    /**
     * 获取会议室管理分页
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    @Operation(summary = "获取会议室管理分页")
    @SaCheckPermission("/biz/meetingroom/page")
    @GetMapping("/biz/meetingroom/page")
    public CommonResult<Page<BizMeetingRoom>> page(BizMeetingRoomPageParam bizMeetingRoomPageParam) {
        return CommonResult.data(bizMeetingRoomService.page(bizMeetingRoomPageParam));
    }

    /**
     * 添加会议室管理
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    @Operation(summary = "添加会议室管理")
    @CommonLog("添加会议室管理")
    @SaCheckPermission("/biz/meetingroom/add")
    @PostMapping("/biz/meetingroom/add")
    public CommonResult<String> add(@RequestBody @Valid BizMeetingRoomAddParam bizMeetingRoomAddParam) {
        bizMeetingRoomService.add(bizMeetingRoomAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑会议室管理
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    @Operation(summary = "编辑会议室管理")
    @CommonLog("编辑会议室管理")
    @SaCheckPermission("/biz/meetingroom/edit")
    @PostMapping("/biz/meetingroom/edit")
    public CommonResult<String> edit(@RequestBody @Valid BizMeetingRoomEditParam bizMeetingRoomEditParam) {
        bizMeetingRoomService.edit(bizMeetingRoomEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除会议室管理
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    @Operation(summary = "删除会议室管理")
    @CommonLog("删除会议室管理")
    @SaCheckPermission("/biz/meetingroom/delete")
    @PostMapping("/biz/meetingroom/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<BizMeetingRoomIdParam> bizMeetingRoomIdParamList) {
        bizMeetingRoomService.delete(bizMeetingRoomIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取会议室管理详情
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    @Operation(summary = "获取会议室管理详情")
    @SaCheckPermission("/biz/meetingroom/detail")
    @GetMapping("/biz/meetingroom/detail")
    public CommonResult<BizMeetingRoom> detail(@Valid BizMeetingRoomIdParam bizMeetingRoomIdParam) {
        return CommonResult.data(bizMeetingRoomService.detail(bizMeetingRoomIdParam));
    }

    /**
     * 获取会议室列表
     *
     * @author yong
     * @date  2025/02/17 17:40
     */
    @Operation(summary = "获取会议室列表")
    //@SaCheckPermission("/biz/meetingroom/queryRoomList")
    @GetMapping("/biz/meetingroom/queryRoomList")
    public CommonResult<List<Map<String,Object>>> queryRoomList(BizMeetingRoomPageParam bizMeetingRoomPageParam){
        return CommonResult.data(bizMeetingRoomService.queryRoomList(bizMeetingRoomPageParam));
    }
}
