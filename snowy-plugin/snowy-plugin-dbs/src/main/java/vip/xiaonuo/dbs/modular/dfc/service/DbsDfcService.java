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
package vip.xiaonuo.dbs.modular.dfc.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.dbs.modular.dfc.entity.DbsDfc;
import vip.xiaonuo.dbs.modular.dfc.param.*;
import vip.xiaonuo.dbs.modular.dfc.result.DbsDfcDbsSelectorResult;

import java.util.List;

/**
 * 动态字段配置Service接口
 *
 * @author 每天一点
 * @date  2023/08/04 08:18
 **/
public interface DbsDfcService extends IService<DbsDfc> {

    /**
     * 获取动态字段配置分页
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    Page<DbsDfc> page(DbsDfcPageParam dbsDfcPageParam);

    /**
     * 添加动态字段配置
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    void add(DbsDfcAddParam dbsDfcAddParam);

    /**
     * 编辑动态字段配置
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    void edit(DbsDfcEditParam dbsDfcEditParam);

    /**
     * 删除动态字段配置
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    void delete(List<DbsDfcIdParam> dbsDfcIdParamList);

    /**
     * 获取动态字段配置详情
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     */
    DbsDfc detail(DbsDfcIdParam dbsDfcIdParam);

    /**
     * 获取动态字段配置详情
     *
     * @author 每天一点
     * @date  2023/08/04 08:18
     **/
    DbsDfc queryEntity(String id);

    /**
     * 获取表中字段配置
     *
     * @author 每天一点
     * @date  2023/08/02 21:31
     */
    List<JSONObject> getList(String dbsId, String tableName, String columnName);

    /**
     * 迁移数据
     *
     * @author 每天一点
     * @date  2023/08/02 21:31
     */
    void migrate(DbsDfcMigrateParam dbsDfcMigrateParam);

    /* ====动态字段部分所需要用到的选择器==== */

    /**
     * 获取所有数据源信息
     *
     * @author xuyuxiang
     * @date 2023/2/1 10:43
     **/
    List<DbsDfcDbsSelectorResult> dbsSelector();

    /**
     * 获取所有表信息
     *
     * @author yubaoshan
     * @date 2022/10/25 22:33
     **/
    List<JSONObject> dbTableSelector(DbsDfcDbTableSelectorParam dbsDfcDbTableSelectorParam);

    /**
     * 获取表内所有字段信息
     *
     * @author yubaoshan
     * @date 2022/10/25 22:33
     **/
    List<JSONObject> dbColumnSelector(DbsDfcDbColumnSelectorParam dbsTableColumnParam);



}
