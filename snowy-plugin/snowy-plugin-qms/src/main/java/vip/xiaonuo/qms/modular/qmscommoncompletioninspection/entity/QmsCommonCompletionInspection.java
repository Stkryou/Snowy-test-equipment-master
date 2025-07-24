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
package vip.xiaonuo.qms.modular.qmscommoncompletioninspection.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity.QmsCommonRegistrationDetails;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * qms完工检验表实体
 *
 * @author zhangp
 * @date  2025/07/24 11:00
 **/
@Getter
@Setter
@TableName("biz_qms_common_completion_inspection")
public class QmsCommonCompletionInspection {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 生产任务 */
    @Schema(description = "生产任务")
    private String productTask;

    /** 生产线 */
    @Schema(description = "生产线")
    private String line;

    /** 工序 */
    @Schema(description = "工序")
    private String process;

    /** 班次 */
    @Schema(description = "班次")
    private String workShift;

    /** 产品编码 */
    @Schema(description = "产品编码")
    private String productNumber;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String productName;

    /** 规格型号 */
    @Schema(description = "规格型号")
    private String specifications;

    /** 单据编号 */
    @Schema(description = "单据编号")
    private String documentNubmer;

    /** 检验数量 */
    @Schema(description = "检验数量")
    private Integer checkQuanitty;

    /** 不良数量 */
    @Schema(description = "不良数量")
    private Integer defectiveQuantity;

    /** 检验员 */
    @Schema(description = "检验员")
    private String worker;

    /** 检验日期 */
    @Schema(description = "检验日期")
    private Date checkDate;

    /** 检验方式 */
    @Schema(description = "检验方式")
    private String checkType;

    /** 外观检验 */
    @Schema(description = "外观检验")
    private String visualInspection;

    /** 尺寸检验 */
    @Schema(description = "尺寸检验")
    private String sizeInspection;

    /** 平台测试 */
    @Schema(description = "平台测试")
    private String platformInspection;

    /** 模版 */
    @Schema(description = "模版")
    private String model;

    /** 备注 */
    @Schema(description = "备注")
    private String remarks;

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

    @Schema(description = "明细")
    @TableField(exist = false)
    private List<QmsCommonRegistrationDetails> detailsList;
}
