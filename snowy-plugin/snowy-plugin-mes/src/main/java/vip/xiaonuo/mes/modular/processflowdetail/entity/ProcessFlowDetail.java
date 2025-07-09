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
package vip.xiaonuo.mes.modular.processflowdetail.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.mes.modular.mesfile.entity.BizMesFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 工艺流程明细表实体
 *
 * @author yong
 * @date  2025/02/12 17:08
 **/
@Getter
@Setter
@TableName("BIZ_MES_PROCESS_FLOW_DETAIL")
public class ProcessFlowDetail extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户ID */
    @Schema(description = "租户ID")
    private String tenantId;

    /** 工艺流程编码 */
    @Schema(description = "工艺流程编码")
    private String flowCode;

    /** 工序编码 */
    @Schema(description = "工序编码")
    private String processCode;

    /** 序号 */
    @Schema(description = "序号")
    private Integer processSort;

    /** 描述 */
    @Schema(description = "描述")
    private String notes;

    /** 流程图ID */
    @Schema(description = "流程图ID")
    private String flowChartId;

    /** 电子作业指导书 */
    @Schema(description = "电子作业指导书")
    @TableField(exist = false)
    private List<BizMesFile> sopUrls;;
}
