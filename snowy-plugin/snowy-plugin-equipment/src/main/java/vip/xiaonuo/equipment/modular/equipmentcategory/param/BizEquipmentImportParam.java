package vip.xiaonuo.equipment.modular.equipmentcategory.param;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


/**
 * 设备台账导入参数
 * @date: 2025/3/14 16:31
 * @author: gouyu
 */
@Getter
@Setter
public class BizEquipmentImportParam {

    /**
     * 设备名称
     */
    @ExcelProperty(value = "设备名称")
    private String equipmentName;

    /**
     * 设备分类
     */
    @ExcelProperty(value = "设备分类")
    private String equipmentCategoryName;

    /**
     * 归属部门
     */
    @ExcelProperty(value = "归属部门")
    private String ascription;

    /**
     * 设备规格
     */
    @ExcelProperty(value = "设备规格")
    private String equipmentSpecification;

    /**
     * 设备状态
     */
    @ExcelProperty(value = "设备状态")
    private String status;

    /** 责任人 */
    @ExcelProperty(value = "责任人")
    private String equipmentLaibel;

    /** 设备责任单位 */
    @ExcelProperty(value = "设备责任单位")
    private String equipmentLaibelDept;

    /**
     * 设备供应商
     */
    @ExcelProperty(value = "设备供应商")
    private String equipmentSupplier;

    /**
     * 设备制造商
     */
    @ExcelProperty(value = "设备制造商")
    private String equipmentManufacturer;

    /** 地点 */
    @ExcelProperty(value = "地点")
    private String position;

    /** 启用时间 */
    @ExcelProperty(value = "启用时间")
    private Date enableTime;

    /** 使用年限(年) */
    @ExcelProperty(value = "使用年限(年)")
    private Integer usefulLife;

    /**购买时间**/
    @ExcelProperty(value = "购买时间")
    private Date buyTime;

    /** 出厂时间 */
    @ExcelProperty(value = "出厂时间")
    private Date outFactoryTime;

    /** 管理等级 */
    @ExcelProperty(value = "管理等级")
    private String managementLevel;

    /** 备注 */
    @ExcelProperty(value = "备注")
    private String equipmentRemark;

    /**
     * 上次维保时间
     */
    private Date lastMaintenanceTime;

    /**
     * 维保周期
     */
    private Integer maintenanceCycle;

    /**
     * 下次维保时间
     */
    private Date nextMaintenanceTime;

    /**
     * 判断
     */
    private String judgment;


    /**
     * 提前天数
     */
    private Integer daysInAdvance;


    /**
     * 保管部门
     */
    private String custodialDepartment;

    /**
     * 工厂位置
     */
    private String factoryLocation;

    /**
     * 维护结果
     */
    private String maintenanceResult;

    /**
     * 类别
     */
    private String category;

    /**
     * 校准日期
     */
    private Date calibrationDate;

    /**
     * 校准证书编号
     */
    private String calibrationCertificateNumber;

    /**
     * 校准结果
     */
    private String calibrationResult;

    /**
     * 校验周期
     */
    private Integer calibrationCycle;

    /**
     * 计划校准日期
     */
    private Date scheduledCalibrationDate;

    /**
     * 报告有效性
     */
    private String reportValidity;


    /** 扩展信息 */
    private String extJson;

    /**
     * 设备单位
     */
    private String equipmentUnit;

    /**
     * 设备序列号
     */
    private String equipmentSerialNumber;

    /** 设备条码 */
    @ExcelProperty(value = "设备条码")
    private String equipmentBillCode;

    /** RFID编码 */
    private String rfidNumber;

    /** 租户id */
    private String tenantId;

}
