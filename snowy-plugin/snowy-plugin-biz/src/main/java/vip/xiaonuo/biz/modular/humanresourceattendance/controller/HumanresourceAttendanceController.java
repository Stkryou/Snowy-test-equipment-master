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
package vip.xiaonuo.biz.modular.humanresourceattendance.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.annotation.CommonLog;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.biz.modular.humanresourceattendance.entity.HumanresourceAttendance;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendanceAddParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendanceEditParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendanceIdParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.param.HumanresourceAttendancePageParam;
import vip.xiaonuo.biz.modular.humanresourceattendance.service.HumanresourceAttendanceService;

import jakarta.annotation.Resource;
import javax.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 人事管理_假勤管理控制器
 *
 * @author zhangp
 * @date  2025/05/06 17:02
 */
@Tag(name = "人事管理_假勤管理控制器")
@RestController
@Validated
public class HumanresourceAttendanceController {

    @Resource
    private HumanresourceAttendanceService humanresourceAttendanceService;

    /**
     * 获取人事管理_考勤统计
     *
     * @author zhangp
     * @date  2025/05/06 17:02
     */
    @Operation(summary = "假勤管理_考勤统计")
    @SaCheckPermission("/biz/humanresourcerecord/statistical ")
    @GetMapping("/biz/humanresourcerecord/statistical ")
    public CommonResult<Object> statistical (JSONObject params) {
        return CommonResult.data(humanresourceAttendanceService.statistical(params));
    }

}
