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
package vip.xiaonuo.biz.modular.flowrlzylzsqb.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 工作流-人力资源-离职申请表实体
 *
 * @author zhangp
 * @date  2025/06/24 11:30
 **/
@Getter
@Setter
@TableName("BIZ_FLOW_RLZY_LZSQB")
public class BizFlowRlzyLzsqb extends CommonEntity {

    /** 人力资源部意见 */
    @Schema(description = "人力资源部意见")
    private String rlzybyj;

    /** 部门负责人意见 */
    @Schema(description = "部门负责人意见")
    private String bmfzryj;

    /** 车间主任意见 */
    @Schema(description = "车间主任意见")
    private String cjzryj;

    /** 退房交接经办人 */
    @Schema(description = "退房交接经办人")
    private String tfjbr;

    /** 劳保交接经办人 */
    @Schema(description = "劳保交接经办人")
    private String lbjbr;

    /** 工作交接经办人 */
    @Schema(description = "工作交接经办人")
    private String gzjbr;

    /** 退房交接 */
    @Schema(description = "退房交接")
    private String tfjj;

    /** 劳保交接 */
    @Schema(description = "劳保交接")
    private String lbjj;

    /** 工作交接 */
    @Schema(description = "工作交接")
    private String gzjj;

    /** 开户行 */
    @Schema(description = "开户行")
    private String khh;

    /** 卡号 */
    @Schema(description = "卡号")
    private String kh;

    /** 预计离职时间 */
    @Schema(description = "预计离职时间")
    private Date yjtime;

    /** 申请离职时间 */
    @Schema(description = "申请离职时间")
    private Date sqtime;

    /** 离职原因 */
    @Schema(description = "离职原因")
    private String yy;

    /** 家庭住址 */
    @Schema(description = "家庭住址")
    private String dizhi;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String dh;

    /** 身份证号 */
    @Schema(description = "身份证号")
    private String idcard;

    /** 工种 */
    @Schema(description = "工种")
    private String gz;

    /** 车间 */
    @Schema(description = "车间")
    private String cj;

    /** 进厂时间 */
    @Schema(description = "进厂时间")
    private Date jcsj;

    /** 年龄 */
    @Schema(description = "年龄")
    private String nn;

    /** 性别 */
    @Schema(description = "性别")
    private String xb;

    /** 姓名 */
    @Schema(description = "姓名")
    private String xm;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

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
