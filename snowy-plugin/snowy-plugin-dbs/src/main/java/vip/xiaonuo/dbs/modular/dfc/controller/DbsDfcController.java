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
package vip.xiaonuo.dbs.modular.dfc.controller;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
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
import vip.xiaonuo.dbs.modular.dfc.entity.DbsDfc;
import vip.xiaonuo.dbs.modular.dfc.param.*;
import vip.xiaonuo.dbs.modular.dfc.result.DbsDfcDbsSelectorResult;
import vip.xiaonuo.dbs.modular.dfc.service.DbsDfcService;
import javax.validation.Valid;
import java.util.List;

/**
 * 动态字段配置控制器
 *
 * @author 每天一点
 * @date  2023/08/04 08:18
 */
@Tag(name = "动态字段配置控制器")
@ApiSupport(author = "SNOWY_TEAM", order = 1)
@RestController
@Validated
public class DbsDfcController {

    @Resource
    private DbsDfcService dbsDfcService;

    /**
     * 获取动态字段配置分页
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 1)
    @Operation(summary = "获取动态字段配置分页")
    @GetMapping("/dbs/dfc/page")
    public CommonResult<Page<DbsDfc>> page(DbsDfcPageParam dbsDfcPageParam) {
        return CommonResult.data(dbsDfcService.page(dbsDfcPageParam));
    }

    /**
     * 添加动态字段配置
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 2)
    @Operation(summary = "添加动态字段配置")
    @CommonLog("添加动态字段配置")
    @PostMapping("/dbs/dfc/add")
    public CommonResult<String> add(@RequestBody @Valid DbsDfcAddParam dbsDfcAddParam) {
        dbsDfcService.add(dbsDfcAddParam);
        return CommonResult.ok();
    }

    /**
     * 编辑动态字段配置
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 3)
    @Operation(summary = "编辑动态字段配置")
    @CommonLog("编辑动态字段配置")
    @PostMapping("/dbs/dfc/edit")
    public CommonResult<String> edit(@RequestBody @Valid DbsDfcEditParam dbsDfcEditParam) {
        dbsDfcService.edit(dbsDfcEditParam);
        return CommonResult.ok();
    }

    /**
     * 删除动态字段配置
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 4)
    @Operation(summary = "删除动态字段配置")
    @CommonLog("删除动态字段配置")
    @PostMapping("/dbs/dfc/delete")
    public CommonResult<String> delete(@RequestBody @Valid @NotEmpty(message = "集合不能为空")
                                                   List<DbsDfcIdParam> dbsDfcIdParamList) {
        dbsDfcService.delete(dbsDfcIdParamList);
        return CommonResult.ok();
    }

    /**
     * 获取动态字段配置详情
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 5)
    @Operation(summary = "获取动态字段配置详情")
    @GetMapping("/dbs/dfc/detail")
    public CommonResult<DbsDfc> detail(@Valid DbsDfcIdParam dbsDfcIdParam) {
        return CommonResult.data(dbsDfcService.detail(dbsDfcIdParam));
    }

    /**
     * 迁移数据
     *
     * @author 每天一点
     * @date 2023/8/7 22:53
     */
    @ApiOperationSupport(order = 6)
    @Operation(summary = "迁移数据")
    @PostMapping("/dbs/dfc/migrate")
    public CommonResult<String> migrate(@RequestBody @Valid DbsDfcMigrateParam dbsDfcMigrateParam) {
        dbsDfcService.migrate(dbsDfcMigrateParam);
        return CommonResult.ok();
    }

    /* ====动态字段部分所需要用到的选择器==== */
    /**
     * 获取所有数据源信息
     *
     * @author yubaoshan
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 7)
    @Operation(summary = "获取所有数据源信息")
    @GetMapping("/dbs/dfc/dbsSelector")
    public CommonResult<List<DbsDfcDbsSelectorResult>> dbsSelector() {
        return CommonResult.data(dbsDfcService.dbsSelector());
    }

    /**
     * 根据数据源对应库所有表信息
     *
     * @author yubaoshan
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 8)
    @Operation(summary = "获取当前库所有表信息")
    @GetMapping("/dbs/dfc/dbTableSelector")
    public CommonResult<List<JSONObject>> dbTableSelector(@Valid DbsDfcDbTableSelectorParam dbsDfcDbTableSelectorParam) {
        return CommonResult.data(dbsDfcService.dbTableSelector(dbsDfcDbTableSelectorParam));
    }

    /**
     * 获取对应库数据表内所有字段信息
     *
     * @author yubaoshan
     * @date 2022/4/24 20:00
     */
    @ApiOperationSupport(order = 9)
    @Operation(summary = "获取当前库数据表内所有字段信息")
    @GetMapping("/dbs/dfc/dbColumnSelector")
    public CommonResult<List<JSONObject>> dbColumnSelector(@Valid DbsDfcDbColumnSelectorParam dbsDfcDbColumnSelectorParam) {
        return CommonResult.data(dbsDfcService.dbColumnSelector(dbsDfcDbColumnSelectorParam));
    }

}
