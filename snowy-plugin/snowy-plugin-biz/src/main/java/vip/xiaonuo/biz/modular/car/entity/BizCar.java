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
package vip.xiaonuo.biz.modular.car.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.util.Date;
import java.util.List;

/**
 * 车辆信息 实体
 *
 * @author yjy
 * @date  2025/01/21 12:15
 **/
@Getter
@Setter
@TableName("BIZ_CAR")
public class BizCar extends CommonEntity {

    /** 是否启用 */
    @Schema(description = "是否启用")
    private Integer carStatus;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 车辆名称 */
    @Schema(description = "车辆名称")
    private String carName;

    /** 车辆类型 */
    @Schema(description = "车辆类型")
    private String carType;

    /** 车辆所属类型 */
    @Schema(description = "车辆所属类型")
    private String carVehicleType;

    /** 车辆型号 */
    @Schema(description = "车辆型号")
    private String carModelNumber;

    /** 车牌 */
    @Schema(description = "车牌")
    private String carLicensePlate;

    /** 车牌识别代码 */
    @Schema(description = "车牌识别代码")
    private String carIdentificationNumber;

    /** 购置价格 */
    @Schema(description = "购置价格")
    private Integer carPrice;

    /** 年检时间 */
    @Schema(description = "年检时间")
    private Date carAnnualInspectionTime;

    /** 保险过期时间时间 */
    @Schema(description = "保险过期时间时间")
    private Date insuranceExpireTime;

    @Schema(description = "车辆使用状态(0:闲置 1:使用中 2:维修 3:报废)")
    private Integer carUseStatus;




    /** 相关附件 */
    @Schema(description = "相关附件")
    @TableField(exist = false)
    private List<BizOAFile> carAnnex;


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
