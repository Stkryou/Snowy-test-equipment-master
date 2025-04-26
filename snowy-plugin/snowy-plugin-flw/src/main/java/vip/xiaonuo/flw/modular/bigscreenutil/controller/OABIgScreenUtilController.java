package vip.xiaonuo.flw.modular.bigscreenutil.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.flw.modular.bigscreenutil.service.OABigScreenUtilService;

@Tag(name = "oa大屏管理")
@RestController
@Validated
public class OABIgScreenUtilController {


    @Autowired
    private OABigScreenUtilService bigScreenService;


    @Operation(summary = "大屏数据获取")
    @SaCheckPermission("/flw/bigscreen/getdata")
    @GetMapping("/flw/bigscreen/getdata")
    public CommonResult<JSONObject> getData(){

        return CommonResult.data(bigScreenService.getData());
    }
}
