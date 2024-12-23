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
package vip.xiaonuo.dev.modular.dm.param;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * 动态字段配置添加参数
 *
 * @author 每天一点
 * @date 2023/08/04 08:18
 **/
@Getter
@Setter
public class DevDmEditColumnParam {

    /**
     * 数据源
     */
    @Schema(description = "数据源")
    @NotEmpty(message = "dbsId不能为空")
    private String dbsId;

    /**
     * 表名称
     */
    @Schema(description = "表名称")
    @NotEmpty(message = "tableName不能为空")
    private String tableName;

    /**
     * 旧字段名称
     */
    @Schema(description = "旧字段名称")
    @NotEmpty(message = "columnName不能为空")
    private String columnName;

    /**
     * 新表名称
     */
    @Schema(description = "新表名称")
    @NotEmpty(message = "newColumnName不能为空")
    private String newColumnName;

    /**
     * 字段类型
     */
    @Schema(description = "字段类型")
    @NotEmpty(message = "columnType不能为空")
    private String columnType;

    /**
     * 字段长度
     */
    @Schema(description = "字段长度")
    private Integer columnLength = 0;

    /**
     * 字段注释
     */
    @Schema(description = "字段注释")
    @NotEmpty(message = "columnRemark不能为空")
    private String columnRemark;

    /**
     * 插入位置：在某个字段名之后
     */
    @Schema(description = "插入位置：在某个字段名之后")
    private String afterColumnName;
}
