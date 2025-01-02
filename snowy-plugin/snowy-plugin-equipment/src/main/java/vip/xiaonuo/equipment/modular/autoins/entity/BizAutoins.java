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
package vip.xiaonuo.equipment.modular.autoins.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 流水号表实体
 *
 * @author wsx
 * @date  2024/12/30 14:55
 **/
@Getter
@Setter
@TableName("BIZ_AUTOINS")
public class BizAutoins {

    /** ID */
    @TableId
    @Schema(description = "ID")
    private Integer id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 当前日期 */
    @Schema(description = "当前日期")
    private String insDate;

    /** 流水类型 */
    @Schema(description = "流水类型")
    private String insName;

    /** 流水号 */
    @Schema(description = "流水号")
    private Integer insNumber;
}
