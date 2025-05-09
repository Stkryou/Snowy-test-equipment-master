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
package vip.xiaonuo.erp.modular.erpcustom.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.hutool.json.JSONObject;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * ERP客户表实体
 *
 * @author zhangp
 * @date  2025/04/28 17:19
 **/
@Getter
@Setter
@TableName("BIZ_ERP_CUSTOM")
public class ErpCustom {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 客户编码 */
    @Schema(description = "客户编码")
    private String customNumber;

    /** 客户名称 */
    @Schema(description = "客户名称")
    private String customName;

    /** 客户分类 */
    @Schema(description = "客户分类")
    private String type;

    /** 客户来源 */
    @Schema(description = "客户来源")
    private String customResource;

    /** 价格等级 */
    @Schema(description = "价格等级")
    private String priveLevel;

    /** 结算周期 */
    @Schema(description = "结算周期")
    private String settlementCycle;

    /** 客户标签 */
    @Schema(description = "客户标签")
    private String customLable;

    /** 客户所在地区 */
    @Schema(description = "客户所在地区")
    private String location;

    /** 具体地址 */
    @Schema(description = "具体地址")
    private String locarionDetail;

    /** 发票抬头 **/
    @Schema(description ="发票抬头")
    private String invoiceHeader;

    /** 发票税号 **/
    @Schema(description ="发票税号")
    private String taxpayerIdentificationNumber;

    /** 税种 **/
    @Schema(description ="税种")
    private String dutyType;

    /** 增值税税率 **/
    @Schema(description = "增值税税率")
    private String vatRate;

    /** 开户电话 */
    @Schema(description = "开户电话")
    private String bankPhone;

    /** 开户行名称 */
    @Schema(description = "开户行名称")
    private String bankName;

    /** 开户账号 */
    @Schema(description = "开户账号")
    private String bankCount;

    /** 开户地址 */
    @Schema(description = "收票邮箱")
    private String email;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;
}
