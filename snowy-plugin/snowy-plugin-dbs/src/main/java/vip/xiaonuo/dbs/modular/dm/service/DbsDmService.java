package vip.xiaonuo.dbs.modular.dm.service;

import vip.xiaonuo.dbs.modular.dm.param.*;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmColumnsResult;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmConnectResult;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmInfoListResult;
import vip.xiaonuo.dbs.modular.dm.result.DbsDmTablesResult;

import java.util.List;

/**
 * 获取数据库连接
 * @author 每天一点
 */
public interface DbsDmService {

    /**
     * 获取数据库连接
     *
     * @param dbsId 数据源
     * @return JSONObject
     */
    DbsDmConnectResult dbConnect(String dbsId);

    /**
     * 获取所有数据源信息
     *
     * @author xuyuxiang
     * @date 2023/2/1 10:43
     **/
    List<DbsDmInfoListResult> dbInfoList();

    /**
     * 获取所有表信息
     *
     * @author yubaoshan
     * @date 2022/10/25 22:33
     **/
    List<DbsDmTablesResult> tables(DbsDmTablesParam dbsDmTablesParam);

    /**
     * 查询指定数据源中的所有表
     *
     * @author xuyuxiang
     * @date 2023/2/1 10:31
     **/
    List<DbsDmTablesResult> queryTables(String url, String userName, String password);

    /**
     * 添加数据库表
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void addTable(DbsDmAddTableParam dbsDmAddTableParam);

    /**
     * 添加数据库表
     * @param url
     * @param userName
     * @param password
     * @param tableName
     * @param tableRemark
     */
    void addTableData(String url, String userName, String password, String tableName, String tableRemark);

    /**
     * 编辑数据库表
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void editTable(DbsDmEditTableParam dbsDmEditTableParam);

    /**
     * 编辑数据库表
     * @param url
     * @param userName
     * @param password
     * @param tableName
     * @param newTableName
     * @param tableRemark
     */
    void editTableData(String url, String userName, String password, String tableName, String newTableName, String tableRemark);


    /**
     * 删除数据库表
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void deleteTable(DbsDmDeleteTableParam dbsDmDeleteTableParam);

    /**
     * 删除数据库表
     * @param url
     * @param username
     * @param password
     * @param tableName
     */
    void deleteTableData(String url, String username, String password, String tableName);

    /**
     * 获取表内所有字段信息
     *
     * @author yubaoshan
     * @date 2022/10/25 22:33
     **/
    List<DbsDmColumnsResult> columns(DbsDmColumnsParam dbsDmColumnsParam);

    /**
     * 查询指定数据源中指定表的所有字段
     *
     * @author xuyuxiang
     * @date 2023/2/1 11:09
     **/
    List<DbsDmColumnsResult> queryTableColumns(String url, String userName, String password, String tableName);

    /**
     * 添加数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void addColumn(DbsDmAddColumnParam dbsDmAddColumnParam);

    /**
     * 添加数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     **/
    void addColumnData(String url, String userName, String password, DbsDmAddColumnParam dbsDmAddColumnParam);

    /**
     * 编辑数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void editColumn(DbsDmEditColumnParam dbsDmEditColumnParam);

    /**
     * 编辑数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     **/
    void editColumnData(String url, String username, String password, DbsDmEditColumnParam dbsDmEditColumnParam);

    /**
     * 删除数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void deleteColumn(DbsDmDeleteColumnParam dbsDmDeleteColumnParam);

    /**
     * 删除数据库字段
     *
     * @author 每天一点
     * @date 2024/3/21 23:31
     */
    void deleteColumnData(String url, String username, String password, String tableName, String columnName);
}
