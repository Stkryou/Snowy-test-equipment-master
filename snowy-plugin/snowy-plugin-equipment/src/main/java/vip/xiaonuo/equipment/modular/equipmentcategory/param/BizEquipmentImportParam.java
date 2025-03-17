package vip.xiaonuo.equipment.modular.equipmentcategory.param;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;


/**
 * 设备台账导入参数
 * @date: 2025/3/14 16:31
 * @author: gouyu
 * @Param
 * @return
 */
@Getter
@Setter
public class BizEquipmentImportParam {

    /**
     * 设备名称
     * @date: 2025/3/14 18:29
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentName;

    /**
     * 设备分类名称
     * @date: 2025/3/14 18:52
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentCategoryName;

    /**
     * 设备归属单位
     * @date: 2025/3/14 18:54
     * @author: gouyu
     * @Param
     * @return
     */
    private String ascription;

    /**
     * 设备规格
     * @date: 2025/3/14 18:50
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentSpecification;

    private String status;

    /** 设备责任人 */
    private String equipmentLaibel;

    /** 设备责任部门 */
    private String equipmentLaibelDept;

    /**
     * 设备供应商
     * @date: 2025/3/14 18:51
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentSupplier;

    /**
     * 设备制造商
     * @date: 2025/3/14 18:48
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentManufacturer;

    /** 地点 */
    private String position;

    /** 启用时间 */
    private Date enableTime;

    /** 使用年限 */
    private Integer usefulLife;

    /** 出厂时间 */
    private Date outFactoryTime;

    /** 管理等级 */
    private String managementLevel;

    /** 设备备注 */
    private String equipmentRemark;

    /** 扩展信息 */
    private String extJson;

    /**
     * 设备单位
     * @date: 2025/3/14 18:41
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentUnit;

    /**
     * 设备序列号
     * @date: 2025/3/14 18:49
     * @author: gouyu
     * @Param
     * @return
     */
    private String equipmentSerialNumber;

    /** 购买时间 */
    private Date buyTime;

    /** 设备条码 */
    private String equipmentBillCode;

    /** RFID编码 */
    private String rfidNumber;

    /** 租户id */
    private String tenantId;

}
