package vip.xiaonuo.dbs.modular.dm.controller;

import com.github.xiaoymin.knife4j.annotations.ApiOperationSupport;
import com.github.xiaoymin.knife4j.annotations.ApiSupport;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.dbs.modular.dm.param.*;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmColumnsResult;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmInfoListResult;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmTablesResult;
import vip.xiaonuo.dbs.modular.dm.service.DbsDmService;

import javax.validation.Valid;
import java.util.List;

/**
 * 数据库管理控制器
 *
 * @author 每天一点
 * @date  2023/08/04 08:18
 */
@Tag(name = "数据建模控制器")
@ApiSupport(author = "SNOWY_TEAM", order = 11)
@RestController
@Validated
public class DbsDmController {
    @Resource
    private DbsDmService dbsDmService;

    /**
     * 获取所有数据源信息
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 1)
    @Operation(summary = "获取所有数据源信息")
    @GetMapping("/dbs/dm/dbInfoList")
    public CommonResult<List<DbsDmInfoListResult>> dbInfoList() {
        return CommonResult.data(dbsDmService.dbInfoList());
    }

    /**
     * 获取所有表信息
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 2)
    @Operation(summary = "获取所有表信息")
    @GetMapping("/dbs/dm/tables")
    public CommonResult<List<DbsDmTablesResult>> tables(DbsDmTablesParam dbsDmTablesParam) {
        return CommonResult.data(dbsDmService.tables(dbsDmTablesParam));
    }

    /**
     * 添加数据库表
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    @ApiOperationSupport(order = 3)
    @Operation(summary = "添加数据库表")
    @PostMapping("/dbs/dm/addTable")
    public CommonResult<String> addTable(@RequestBody @Valid DbsDmAddTableParam dbsDmAddTableParam) {
        dbsDmService.addTable(dbsDmAddTableParam);
        return CommonResult.ok();
    }

    /**
     * 修改数据库表
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    @ApiOperationSupport(order = 4)
    @Operation(summary = "编辑数据库表")
    @PostMapping("/dbs/dm/editTable")
    public CommonResult<String> editTable(@RequestBody @Valid DbsDmEditTableParam dbsDmEditTableParam) {
        dbsDmService.editTable(dbsDmEditTableParam);
        return CommonResult.ok();
    }
    /**
     * 修改数据库表
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    @ApiOperationSupport(order = 5)
    @Operation(summary = "删除数据库表")
    @PostMapping("/dbs/dm/deleteTable")
    public CommonResult<String> deleteTable(@RequestBody @Valid DbsDmDeleteTableParam dbsDmDeleteTableParam) {
        dbsDmService.deleteTable(dbsDmDeleteTableParam);
        return CommonResult.ok();
    }


    /**
     * 获取表内所有字段信息
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    @ApiOperationSupport(order = 6)
    @Operation(summary = "获取表内所有字段信息")
    @GetMapping("/dbs/dm/columns")
    public CommonResult<List<DbsDmColumnsResult>> columns(DbsDmColumnsParam dbsDmColumnsParam) {
        return CommonResult.data(dbsDmService.columns(dbsDmColumnsParam));
    }

    /**
     * 添加数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    @ApiOperationSupport(order = 7)
    @Operation(summary = "添加数据库字段")
    @PostMapping("/dbs/dm/addColumn")
    public CommonResult<String> addColumn(@RequestBody @Valid DbsDmAddColumnParam dbsDmAddColumnParam) {
        dbsDmService.addColumn(dbsDmAddColumnParam);
        return CommonResult.ok();
    }

    /**
     * 编辑数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    @ApiOperationSupport(order = 8)
    @Operation(summary = "编辑数据库字段")
    @PostMapping("/dbs/dm/editColumn")
    public CommonResult<String> editColumn(@RequestBody @Valid DbsDmEditColumnParam dbsDmEditColumnParam) {
        dbsDmService.editColumn(dbsDmEditColumnParam);
        return CommonResult.ok();
    }

    /**
     * 删除数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    @ApiOperationSupport(order = 9)
    @Operation(summary = "删除数据库字段")
    @PostMapping("/dbs/dm/deleteColumn")
    public CommonResult<String> deleteColumn(@RequestBody @Valid DbsDmDeleteColumnParam dbsDmDeleteColumnParam) {
        dbsDmService.deleteColumn(dbsDmDeleteColumnParam);
        return CommonResult.ok();
    }
}
