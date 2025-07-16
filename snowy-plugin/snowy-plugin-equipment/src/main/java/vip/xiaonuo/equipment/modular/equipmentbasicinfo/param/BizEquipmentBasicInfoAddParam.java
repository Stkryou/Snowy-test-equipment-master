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
package vip.xiaonuo.equipment.modular.equipmentbasicinfo.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import vip.xiaonuo.equipment.modular.equipmentparameter.entity.BizEquipmentParameter;
import vip.xiaonuo.equipment.modular.equipmentstaff.entity.BizEquipmentStaff;

import java.util.Date;
import java.util.List;

/**
 * 设备信息添加参数
 *
 * @author wsx
 * @date  2024/12/27 14:12
 **/
@Getter
@Setter
public class BizEquipmentBasicInfoAddParam {

    /** 设备名称 */
    @Schema(description = "设备名称")
    private String equipmentName;

    /** 设备编号 */
    @Schema(description = "设备编号")
    private String equipmentNumber;

    /** 设备单位 */
    @Schema(description = "设备单位")
    private String equipmentUnit;

    /** 设备分类ID */
    @Schema(description = "设备分类ID")
    private String equipmentCategoryId;

    /** 管理等级 */
    @Schema(description = "管理等级")
    private String managementLevel;

    /** 归属组织 */
    @Schema(description = "归属组织")
    private String ascription;

    /** 设备规格 */
    @Schema(description = "设备规格")
    private String equipmentSpecification;

    /** 设备状态 */
    @Schema(description = "设备状态")
    private String status;

    /** 设备制造商 */
    @Schema(description = "设备制造商")
    private String equipmentManufacturer;

    /** 设备序列号 */
    @Schema(description = "设备序列号")
    private String equipmentSerialNumber;

    /** 出厂时间 */
    @Schema(description = "出厂时间")
    private Date outFactoryTime;

    /** 设备供应商 */
    @Schema(description = "设备供应商")
    private String equipmentSupplier;

    /** 购买时间 */
    @Schema(description = "购买时间")
    private Date buyTime;

    /** 启用时间 */
    @Schema(description = "启用时间")
    private Date enableTime;

    /** 使用年限 */
    @Schema(description = "使用年限")
    private Integer usefulLife;

    /** 地点 */
    @Schema(description = "地点")
    private String position;

    /** RFID编码 */
    @Schema(description = "RFID编码")
    private String rfidNumber;

    /** 设备责任人 */
    @Schema(description = "设备责任人")
    private String equipmentLaibel;

    /** 设备责任部门 */
    @Schema(description = "设备责任部门")
    private String equipmentLaibelDept;

    /** 设备条码 */
    @Schema(description = "设备条码")
    private String equipmentBillCode;

    /** 设备备注 */
    @Schema(description = "设备备注")
    private String equipmentRemark;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /**
     * 上次维保时间
     */
    @Schema(description = "上次维保时间")
    private Date lastMaintenanceTime;

    /**
     * 维保周期
     */
    @Schema(description = "维保周期")
    private Integer maintenanceCycle;

    /**
     * 下次维保时间
     */
    @Schema(description = "下次维保时间")
    private Date nextMaintenanceTime;


    /**
     * 判断
     */
    @Schema(description = "判断")
    private String judgment;


    /**
     * 提前天数
     */
    @Schema(description = "提前天数")
    private Integer daysInAdvance;


    /**
     * 保管部门
     */
    @Schema(description = "保管部门")
    private String custodialDepartment;

    /**
     * 工厂位置
     */
    @Schema(description = "工厂位置")
    private String factoryLocation;

    /**
     * 维护结果
     */
    @Schema(description = "维护结果")
    private String maintenanceResult;

    /**
     * 类别
     */
    @Schema(description = "类别")
    private String category;

    /**
     * 校准证书编号
     */
    @Schema(description = "校准证书编号")
    private String calibrationCertificateNumber;

    /**
     * 校准结果
     */
    @Schema(description = "校准结果")
    private String calibrationResult;

    /**
     * 是否需要校准
     */
    @Schema(description = "是否需要校准")
    private Boolean needCalibration;

    /**
     * 校准日期
     */
    @Schema(description = "校准日期")
    private Date calibrationDate;

    /**
     * 校验周期
     */
    @Schema(description = "校验周期")
    private Integer calibrationCycle;

    /**
     * 计划校准日期
     */
    @Schema(description = "计划校准日期")
    private Date scheduledCalibrationDate;

    /**
     * 校准预警
     */
    @Schema(description = "校准预警")
    private String calibrationWarning;

    /**
     * 报告有效性
     */
    @Schema(description = "报告有效性")
    private String reportValidity;


    @Schema(description = "设备参数列表")
    List<BizEquipmentParameter> bizEquipmentParameterList;

    @Schema(description = "设备负责人")
    private List<BizEquipmentStaff> bizEquipmentStaffList;


}
