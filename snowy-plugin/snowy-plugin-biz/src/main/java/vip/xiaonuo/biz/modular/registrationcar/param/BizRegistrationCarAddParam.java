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
package vip.xiaonuo.biz.modular.registrationcar.param;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 用车登记添加参数
 *
 * @author yjy
 * @date  2025/01/21 15:49
 **/
@Getter
@Setter
public class BizRegistrationCarAddParam {

    /** 用车人 */
    @Schema(description = "用车人")
    private String carUseId;

    /** 车辆id */
    @Schema(description = "车辆id")
    private String carId;

    @Schema(description = "组织id")
    private String orgId;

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

    /** 出发里程 */
    @Schema(description = "出发里程")
    private String carBeginMileage;

    /** 还车里程 */
    @Schema(description = "还车里程")
    private String carEndMileage;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
