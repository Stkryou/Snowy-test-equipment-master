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
package vip.xiaonuo.dbs.modular.dfc.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

/**
 * 动态字段配置实体
 *
 * @author 每天一点
 * @date  2023/08/04 08:18
 **/
@Getter
@Setter
@TableName("EXT_DFC")
public class DbsDfc extends CommonEntity implements TransPojo {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 数据源 */
    @Schema(description = "数据源")
    private String dbsId;

    /** 表名称 */
    @Schema(description = "表名称")
    private String tableName;

    /** 字段名称 */
    @Schema(description = "字段名称")
    private String columnName;

    /** 排序码 */
    @Schema(description = "排序码")
    private Integer sortCode;

    /** 表单域属性名 */
    @Schema(description = "表单域属性名")
    private String name;

    /** 标签文本 */
    @Schema(description = "标签文本")
    private String label;

    /** 必填 */
    @Schema(description = "必填")
    private Integer required;

    /** 提示语 */
    @Schema(description = "提示语")
    private String placeholder;

    /** 字段类型 */
    @Schema(description = "字段类型")
    private String type;

    /** 选择项类型 */
    @Schema(description = "选择项类型")
    private String selectOptionType;

    /** 字典 */
    @Schema(description = "字典")
    private String dictTypeCode;

    /** 选择项api地址 */
    @Schema(description = "选择项api地址")
    private String selOptionApiUrl;

    /** 已选择数据api地址 */
    @Schema(description = "已选择数据api地址")
    private String selDataApiUrl;

    /** 是否多选 */
    @Schema(description = "是否多选")
    private Integer isMultiple;

    /** 状态 */
    @Schema(description = "状态")
    private String status;
}
