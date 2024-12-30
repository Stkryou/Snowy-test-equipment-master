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
package vip.xiaonuo.dbs.modular.dfc.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.jdbc.support.JdbcUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.dbs.api.DbsApi;
import vip.xiaonuo.dbs.modular.dfc.entity.DbsDfc;
import vip.xiaonuo.dbs.modular.dfc.enums.DevDfcEnum;
import vip.xiaonuo.dbs.modular.dfc.mapper.DbsDfcMapper;
import vip.xiaonuo.dbs.modular.dfc.param.*;
import vip.xiaonuo.dbs.modular.dfc.result.DbsDfcDbsSelectorResult;
import vip.xiaonuo.dbs.modular.dfc.service.DbsDfcService;
import vip.xiaonuo.dbs.modular.dm.param.DbsDmColumnsParam;
import vip.xiaonuo.dbs.modular.dm.param.DbsDmTablesParam;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmConnectResult;
import vip.xiaonuo.dbs.modular.dm.service.DbsDmService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 动态字段配置Service接口实现类
 *
 * @author 每天一点
 * @date 2023/08/04 08:18
 **/
@Service
public class DbsDfcServiceImpl extends ServiceImpl<DbsDfcMapper, DbsDfc> implements DbsDfcService {

    @Resource
    private DbsDmService dbsDmService;

    @Resource
    private DbsApi dbsApi;

    @Override
    public Page<DbsDfc> page(DbsDfcPageParam dbsDfcPageParam) {
        QueryWrapper<DbsDfc> queryWrapper = new QueryWrapper<DbsDfc>().checkSqlInjection();
        if (ObjectUtil.isNotEmpty(dbsDfcPageParam.getDbsId())) {
            queryWrapper.lambda().eq(DbsDfc::getDbsId, dbsDfcPageParam.getDbsId());
        }
        if (ObjectUtil.isNotEmpty(dbsDfcPageParam.getTableName())) {
            queryWrapper.lambda().eq(DbsDfc::getTableName, dbsDfcPageParam.getTableName());
        }
        if (ObjectUtil.isNotEmpty(dbsDfcPageParam.getColumnName())) {
            queryWrapper.lambda().eq(DbsDfc::getColumnName, dbsDfcPageParam.getColumnName());
        }
        if (ObjectUtil.isAllNotEmpty(dbsDfcPageParam.getSortField(), dbsDfcPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(dbsDfcPageParam.getSortOrder());
            queryWrapper.orderBy(true, dbsDfcPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(dbsDfcPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(DbsDfc::getDbsId).orderByAsc(DbsDfc::getTableName).orderByAsc(DbsDfc::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(DbsDfcAddParam dbsDfcAddParam) {
        DbsDfc dbsDfc = BeanUtil.toBean(dbsDfcAddParam, DbsDfc.class);
        boolean repeatName = this.count(new LambdaQueryWrapper<DbsDfc>()
                .eq(DbsDfc::getDbsId, dbsDfc.getDbsId())
                .eq(DbsDfc::getTableName, dbsDfc.getTableName())
                .eq(DbsDfc::getName, dbsDfc.getName())) > 0;
        if (repeatName) {
            throw new CommonException("存在重复的表单域属性名，表单域属性名为：{}", dbsDfc.getName());
        }
        dbsDfc.setStatus(DevDfcEnum.ENABLE.getValue());
        this.save(dbsDfc);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(DbsDfcEditParam dbsDfcEditParam) {
        DbsDfc dbsDfc = this.queryEntity(dbsDfcEditParam.getId());
        BeanUtil.copyProperties(dbsDfcEditParam, dbsDfc);
        boolean repeatName = this.count(new LambdaQueryWrapper<DbsDfc>()
                .eq(DbsDfc::getDbsId, dbsDfc.getDbsId())
                .eq(DbsDfc::getTableName, dbsDfc.getTableName())
                .eq(DbsDfc::getName, dbsDfc.getName())
                .ne(DbsDfc::getId, dbsDfc.getId())) > 0;
        if (repeatName) {
            throw new CommonException("存在重复的表单域属性名，表单域属性名为：{}", dbsDfc.getName());
        }
        this.updateById(dbsDfc);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<DbsDfcIdParam> dbsDfcIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(dbsDfcIdParamList, DbsDfcIdParam::getId));
    }

    @Override
    public DbsDfc detail(DbsDfcIdParam dbsDfcIdParam) {
        return this.queryEntity(dbsDfcIdParam.getId());
    }

    @Override
    public DbsDfc queryEntity(String id) {
        DbsDfc dbsDfc = this.getById(id);
        if (ObjectUtil.isEmpty(dbsDfc)) {
            throw new CommonException("动态字段配置不存在，id值为：{}", id);
        }
        return dbsDfc;
    }

    @Override
    public List<JSONObject> getList(String dbsId, String tableName, String columnName) {
        QueryWrapper<DbsDfc> queryWrapper = new QueryWrapper<DbsDfc>().checkSqlInjection();
        if (ObjectUtil.isNotEmpty(dbsId)) {
            queryWrapper.lambda().eq(DbsDfc::getDbsId, dbsId);
        }
        if (ObjectUtil.isNotEmpty(tableName)) {
            queryWrapper.lambda().eq(DbsDfc::getTableName, tableName);
        }
        if (ObjectUtil.isNotEmpty(columnName)) {
            queryWrapper.lambda().eq(DbsDfc::getColumnName, columnName);
        }
        queryWrapper.lambda().eq(DbsDfc::getStatus, DevDfcEnum.ENABLE.getValue());
        queryWrapper.lambda().orderByAsc(DbsDfc::getSortCode);
        return this.list(queryWrapper)
                .stream()
                .map(item -> JSONUtil.createObj()
                        .set("name", item.getName())
                        .set("label", item.getLabel())
                        .set("type", item.getType())
                        .set("required", item.getRequired())
                        .set("placeholder", item.getPlaceholder())
                        .set("selectOptionType", item.getSelectOptionType())
                        .set("dictTypeCode", item.getDictTypeCode())
                        .set("selOptionApiUrl", item.getSelOptionApiUrl())
                        .set("selDataApiUrl", item.getSelDataApiUrl())
                        .set("isMultiple", item.getIsMultiple())
                )
                .collect(Collectors.toList());
    }

    @Override
    public void migrate(DbsDfcMigrateParam dbsDfcMigrateParam) {
        DbsDmConnectResult dbsDmConnectResult = dbsDmService.dbConnect(dbsDfcMigrateParam.getDbsId());
        this.migrateData(
                dbsDmConnectResult.getUrl(),
                dbsDmConnectResult.getUsername(),
                dbsDmConnectResult.getPassword(),
                dbsDfcMigrateParam
        );
    }

    /**
     * 迁移数据
     *
     * @author 每天一点
     * @date 2023/2/1 10:31
     **/
    private void migrateData(String url, String userName, String password, DbsDfcMigrateParam dbsDfcMigrateParam) {
        Connection conn = null;
        ResultSet rs = null;
        try {
            conn = DriverManager.getConnection(url, userName, password);
            DbsDfc dbsDfc = this.getById(dbsDfcMigrateParam.getId());

            boolean executeUpdateSql = false;
            PreparedStatement preparedStatement = conn.prepareStatement(
                    StrUtil.format(
                            "SELECT COUNT(*) FROM {} WHERE {} IS NOT NULL",
                            dbsDfc.getTableName(),
                            dbsDfcMigrateParam.getMigrateTargetColumnName()
                    )
            );
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                if (resultSet.getInt(1) <= 0) {
                    executeUpdateSql = true;
                }
            }
            if (!executeUpdateSql) {
                preparedStatement.close();
                conn.close();
                throw new CommonException("目标字段存在数据，终止数据迁移");
            }

            if (url.toLowerCase().contains("jdbc:mysql")) {
                preparedStatement = conn.prepareStatement(
                        StrUtil.format(
                                "UPDATE {} SET {} = JSON_UNQUOTE(JSON_EXTRACT({}, '$.{}'))",
                                dbsDfc.getTableName(),
                                dbsDfcMigrateParam.getDfDataStoreColumnName(),
                                dbsDfcMigrateParam.getMigrateTargetColumnName(),
                                dbsDfc.getName()
                        )
                );
            }else {
                throw new CommonException("当前数据库暂不支持数据迁移！");
            }
//            if (!url.toLowerCase().contains("jdbc:mysql")) {
//                preparedStatement = conn.prepareStatement(
//                        StrUtil.format(
//                                "UPDATE {} SET {} = JSON_VALUE({}, '$.{}')",
//                                dbsDfc.getTableName(),
//                                dbsDfcMigrateParam.getDfDataStoreColumnName(),
//                                dbsDfcMigrateParam.getMigrateTargetColumnName(),
//                                dbsDfc.getName()
//                        )
//                );
//            }
            preparedStatement.executeUpdate();
            preparedStatement.close();
            conn.close();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
            throw new CommonException("迁移数据失败");
        } finally {
            JdbcUtils.closeResultSet(rs);
            JdbcUtils.closeConnection(conn);
        }
    }

    /* ====动态字段部分所需要用到的选择器==== */
    @Override
    public List<DbsDfcDbsSelectorResult> dbsSelector() {
        ArrayList<DbsDfcDbsSelectorResult> dbsDbInfoListResults = CollectionUtil.newArrayList();
        // 当前的数据源id等于MASTER 主租户才会有这种情况(过滤掉db隔离的子租户)
        if (dbsApi.getCurrentDataSourceId().equals(dbsApi.getDefaultDataSourceName())){
            // 主租户
            // 自己的数据源
            dbsDbInfoListResults.add(
                    new DbsDfcDbsSelectorResult()
                            .setId(dbsApi.getCurrentDataSourceId())
                            .setPoolName(dbsApi.getCurrentDataSourceName())
            );
            // 主租户除了能选择自己之外，还能选择主租户类型的数据源
            dbsDbInfoListResults.addAll(
                    dbsApi.masterDbsSelector()
                            .stream()
                            .map(jsonObject ->
                                    JSONUtil.toBean(
                                            jsonObject,
                                            DbsDfcDbsSelectorResult.class
                                    )
                            ).toList()
            );
        } else {
            // db隔离子租户
            // 子租户只能选择自己的数据源
            dbsDbInfoListResults.add(
                    new DbsDfcDbsSelectorResult()
                            .setId(dbsApi.getCurrentDataSourceId())
                            .setPoolName(dbsApi.getCurrentDataSourceName())
            );
        }

        return dbsDbInfoListResults;
    }

    @Override
    public List<JSONObject> dbTableSelector(DbsDfcDbTableSelectorParam dbsDfcDbTableSelectorParam) {
        DbsDmTablesParam dbsDmTablesParam = BeanUtil.copyProperties(dbsDfcDbTableSelectorParam, DbsDmTablesParam.class);
        return dbsDmService.tables(dbsDmTablesParam)
                .stream()
                .map(item -> JSONUtil.createObj()
                        .set("tableName", item.getTableName())
                        .set("tableRemark", item.getTableRemark())
                ).collect(Collectors.toList());
    }

    @Override
    public List<JSONObject> dbColumnSelector(DbsDfcDbColumnSelectorParam dbsTableColumnParam) {
        DbsDmColumnsParam dbsDmColumnsParam = BeanUtil.copyProperties(dbsTableColumnParam, DbsDmColumnsParam.class);
        return dbsDmService.columns(dbsDmColumnsParam)
                .stream()
                .map(item -> JSONUtil.createObj()
                        .set("columnName", item.getColumnName())
                        .set("typeName", item.getColumnType())
                        .set("columnRemark", item.getColumnRemark())
                ).collect(Collectors.toList());
    }


}
