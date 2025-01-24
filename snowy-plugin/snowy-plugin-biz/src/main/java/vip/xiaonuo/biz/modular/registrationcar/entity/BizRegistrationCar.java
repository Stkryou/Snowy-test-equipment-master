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
package vip.xiaonuo.biz.modular.registrationcar.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用车登记实体
 *
 * @author yjy
 * @date  2025/01/21 15:49
 **/
@Getter
@Setter
@TableName("BIZ_REGISTRATION_CAR")
public class BizRegistrationCar extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 车辆id */
    @Schema(description = "车辆id")
    @Trans(type = TransType.SIMPLE, target = BizUser.class, fields = "carName", alias = "carId", ref = "carName")
    private String carId;

    @Schema(description = "组织id")
    private String orgId;

    /** 车辆名称 */
    @Schema(description = "车辆名称")
    @TableField(exist = false)
    private String carName;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 用车人 */
    @Schema(description = "用车人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "carUseId", ref = "carUseName")
    private String carUseId;

    /** 用车人 */
    @Schema(description = "用车人")
    @TableField(exist = false)
    private String carUseName;

    /** 用车开始日期 */
    @Schema(description = "用车开始日期")
    private Date carBeginDate;

    /** 用车结束时间 */
    @Schema(description = "用车结束时间")
    private Date carEndTime;

    /** 出发位置 */
    @Schema(description = "出发位置")
    private String carDepartureAddress;

    /** 用车事由 */
    @Schema(description = "用车事由")
    private String carReason;

    /** 停放位置 */
    @Schema(description = "停放位置")
    private String carPickingLocation;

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

    @Schema(description = "还车附件")
    @TableField(exist = false)
    private List<String> carFiles;

    @Schema(description = "还车附件详情")
    @TableField(exist = false)
    private List<Map> carFileList;
}
