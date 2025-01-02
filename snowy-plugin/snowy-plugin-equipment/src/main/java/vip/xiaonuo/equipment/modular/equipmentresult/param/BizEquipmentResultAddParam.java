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
package vip.xiaonuo.equipment.modular.equipmentresult.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import vip.xiaonuo.equipment.modular.equipmentresultdetail.entity.BizEquipmentResultDetail;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 检查结果添加参数
 *
 * @author wsx
 * @date  2024/12/28 13:53
 **/
@Getter
@Setter
public class BizEquipmentResultAddParam {

    /** 任务ID */
    @Schema(description = "任务ID")
    private String taskId;

    /** 巡检点ID */
    @Schema(description = "巡检点ID")
    private String pointId;

    /** 巡检点名称 */
    @Schema(description = "巡检点名称")
    private String pointName;

    /** 巡检人 */
    @Schema(description = "巡检人")
    private String userId;

    /** 巡检时间 */
    @Schema(description = "巡检时间")
    private Date inspectionTime;

    /** 设备检测值 */
    @Schema(description = "设备检测值")
    private BigDecimal inspectionValue;

    /** 巡检点结果(0:异常 1:正常) */
    @Schema(description = "巡检点结果(0:异常 1:正常)")
    private Integer pointResult;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    @Schema(description = "结果详情列表")
    private List<BizEquipmentResultDetail> bizEquipmentResultDetailList;

}
