package vip.xiaonuo.srm.modular.bigscreenutil.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.srm.modular.bigscreenutil.service.BigScreenUtilService;

@Tag(name = "srm大屏管理")
@RestController
@Validated
public class BIgScreenUtilController {


    @Resource
    private BigScreenUtilService bigScreenService;


    @Operation(summary = "大屏数据获取")
    @SaCheckPermission("/srm/bigscreen/getdata")
    @GetMapping("/srm/bigscreen/getdata")
    public CommonResult<JSONObject> getData(){
        return CommonResult.data(bigScreenService.getData());
    }
}
