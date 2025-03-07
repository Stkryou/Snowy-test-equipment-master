package vip.xiaonuo.biz.modular.report.controller;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/3/6
 * \* Time: 19:23
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.simpleframework.xml.core.Validate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.biz.modular.registrationcar.entity.BizRegistrationCar;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarPageParam;
import vip.xiaonuo.biz.modular.report.service.BizReportService;
import vip.xiaonuo.common.pojo.CommonResult;

import java.util.Map;

/**
 * 报表控制器
 *
 * @author y
 * @date  2025/03/6 15:49
 */
@Tag(name = "报表控制器")
@RestController
@Validate
public class BizReportController {
    @Resource
    private BizReportService bizReportService;
    /**
     * 获取大屏数据
     *
     * @author y
     * @date  2025/03/6 15:49
     */
    @Operation(summary = "大屏")
//    @SaCheckPermission("/biz/report/bigScreen")
    @GetMapping("/biz/report/bigScreen")
    public CommonResult<Map<String, Object>> bigScreen() {
        return CommonResult.data(bizReportService.bigScreen());
    }
}
