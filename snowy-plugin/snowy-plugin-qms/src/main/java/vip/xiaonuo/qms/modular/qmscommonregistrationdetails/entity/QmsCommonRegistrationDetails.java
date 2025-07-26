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
package vip.xiaonuo.qms.modular.qmscommonregistrationdetails.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * qms检验登记明细表实体
 *
 * @author zhangp
 * @date  2025/07/24 11:01
 **/
@Getter
@Setter
@TableName("biz_qms_common_registration_details")
public class QmsCommonRegistrationDetails {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 检验表单ID */
    @Schema(description = "检验表单ID")
    private String inspectionId;

    /** 检验项目 */
    @Schema(description = "检验项目")
    private String checkProject;

    /** 标准要求 */
    @Schema(description = "标准要求")
    private String standard;

    /** 规格上线 */
    @Schema(description = "规格上线")
    private String specificationOn;

    /** 规格下线 */
    @Schema(description = "规格下线")
    private String specificationDown;

    /** 检验工具 */
    @Schema(description = "检验工具")
    private String checkTool;

    /** 缺陷判断 */
    @Schema(description = "缺陷判断")
    private String judgment;

    /** 结果 */
    @Schema(description = "结果")
    private String result;

    /** 结论 */
    @Schema(description = "结论")
    private String conclusion;

    @Schema(description = "排序id")
    private String uid;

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
}
