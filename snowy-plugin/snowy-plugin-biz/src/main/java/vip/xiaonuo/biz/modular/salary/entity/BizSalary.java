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
package vip.xiaonuo.biz.modular.salary.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 工资表实体
 *
 * @author wsx
 * @date  2025/02/26 15:21
 **/
@Getter
@Setter
@TableName("BIZ_SALARY")
public class BizSalary extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 用户ID */
    @Schema(description = "用户ID")
    @Trans(type = TransType.SIMPLE, target = BizUser.class, fields = "name", alias = "userId", ref = "userName")
    private String userId;

    /** 手机号 */
    @Schema(description = "手机号")
    private String phone;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 基本工资 */
    @Schema(description = "基本工资")
    private BigDecimal baseSalary;

    /** 绩效工资 */
    @Schema(description = "绩效工资")
    private BigDecimal performancePay;

    /** 加班工资 */
    @Schema(description = "加班工资")
    private BigDecimal overtimePay;

    /** 津贴补贴 */
    @Schema(description = "津贴补贴")
    private BigDecimal allowance;

    /** 社保扣款 */
    @Schema(description = "社保扣款")
    private BigDecimal socialInsurance;

    /** 公积金扣款 */
    @Schema(description = "公积金扣款")
    private BigDecimal housingFund;

    /** 个人所得税 */
    @Schema(description = "个人所得税")
    private BigDecimal incomeTax;

    /** 其他扣款 */
    @Schema(description = "其他扣款")
    private BigDecimal otherDeduction;

    /** 工资发放日期 */
    @Schema(description = "工资发放日期")
    private Date paymentDate;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    @Schema(description = "部门名称")
    private String orgName;

    @Schema(description = "岗位名称")
    private String positionName;

    @Schema(description = "用户名称")
    @TableField(exist = false)
    private String userName;



}
