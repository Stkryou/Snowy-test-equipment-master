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
package vip.xiaonuo.dbs.modular.dbs.provider;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.dynamic.datasource.DynamicRoutingDataSource;
import com.baomidou.dynamic.datasource.creator.DataSourceProperty;
import com.baomidou.dynamic.datasource.creator.DefaultDataSourceCreator;
import com.baomidou.dynamic.datasource.spring.boot.autoconfigure.DynamicDataSourceProperties;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dbs.api.DbsApi;
import vip.xiaonuo.dbs.modular.dbs.service.DbsService;
import vip.xiaonuo.dbs.modular.dbs.entity.DbsStorage;
import vip.xiaonuo.dbs.modular.dbs.param.DbsStorageIdParam;
import vip.xiaonuo.dbs.modular.dbs.param.DbsStorageTableColumnParam;
import vip.xiaonuo.dbs.modular.dbs.result.DbsTableColumnResult;

import javax.sql.DataSource;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 数据源API接口提供者
 *
 * @author xuyuxiang
 * @date 2022/3/8 16:34
 **/
@Service
public class DbsApiProvider implements DbsApi {

    @Resource
    private DataSource dataSource;

    @Resource
    private DbsService dbsStorageService;

    @Resource
    private DefaultDataSourceCreator defaultDataSourceCreator;


    @Override
    public String getDefaultDataSourceName() {
        return new DynamicDataSourceProperties().getPrimary();
    }

    @Override
    public String getCurrentDataSourceName() {
        return dbsStorageService.getCurrentDataSourceName();
    }

    @Override
    public String getCurrentDataSourceId() {
        return dbsStorageService.getCurrentDataSourceId();
    }

    @Override
    public DataSource getCurrentDataSource() {
        return dbsStorageService.getCurrentDataSource();
    }

    @Override
    public void changeDataSource(String name) {
        DynamicRoutingDataSource dynamicRoutingDataSource = (DynamicRoutingDataSource) dataSource;
        Map<String, DataSource> dataSourceMap = dynamicRoutingDataSource.getDataSources();
        if (!dataSourceMap.containsKey(name)){
            // 如果当前数据源池没有，证明是其它的服务模块，查询并添加到数据源池
            DataSource newDataSource;
            try {
                DbsStorage dbsStorage = dbsStorageService.getDataSourceByName(name);
                DataSourceProperty dataSourceProperty = new DataSourceProperty();
                BeanUtil.copyProperties(dbsStorage, dataSourceProperty, true);
                newDataSource = defaultDataSourceCreator.createDataSource(dataSourceProperty);
            } catch (Exception e) {
                throw new CommonException("无法连接该数据源");
            }
            // 蒋数据源添加到进程内动态数据源池
            dataSourceMap.put(name,newDataSource);
        }
        dbsStorageService.changeDataSource(name);
    }

    @Override
    public JSONObject dbsDetail(String dbsId) {
        DbsStorageIdParam dbsStorageIdParam = new DbsStorageIdParam();
        dbsStorageIdParam.setId(dbsId);
        return JSONUtil.parseObj(dbsStorageService.detail(dbsStorageIdParam));
    }

    @Override
    public JSONObject dbsDetailByPoolName(String poolName) {
        return JSONUtil.parseObj(dbsStorageService.detailByPoolName(poolName));
    }

    @Override
    public List<JSONObject> dbsSelector() {
        return dbsStorageService.dbsSelector();
    }

    @Override
    public List<JSONObject> masterDbsSelector() {
        return dbsStorageService.masterDbsSelector();
    }

    @Override
    public List<JSONObject> tenDbsSelector() {
        return dbsStorageService.tenDbsSelector();
    }

    @Override
    public List<String> tableColumns(String tableName) {
        DbsStorageTableColumnParam dbsStorageTableColumnParam = new DbsStorageTableColumnParam();
        dbsStorageTableColumnParam.setTableName(tableName);
        return dbsStorageService.tableColumns(dbsStorageTableColumnParam).stream().map(DbsTableColumnResult::getColumnName)
                .collect(Collectors.toList());
    }

    @Override
    public void changeDataSourceAndInsertDbs(String dbsId) {
        dbsStorageService.changeDataSourceAndInsertDbs(dbsId);
    }
}
