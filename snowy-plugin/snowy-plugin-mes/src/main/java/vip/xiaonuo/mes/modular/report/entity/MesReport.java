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
package vip.xiaonuo.mes.modular.report.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.mes.modular.reportcategory.entity.MesReportCategory;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 报表实体
 *
 * @author qf
 * @date  2025/03/06 22:03
 **/
@Getter
@Setter
@TableName("BIZ_REPORT")
public class MesReport extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 分类ID */
    @Schema(description = "分类ID")
    @Trans(type = TransType.SIMPLE,target = MesReportCategory.class,fields = {"categoryName"})
    private String categoryId;

    /** 报表名称 */
    @Schema(description = "报表名称")
    private String reportName;

    /** 报表内容 */
    @Schema(description = "报表内容")
    private String reportContent;

    /** 周期 */
    @Schema(description = "周期")
    private String reportCycle;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

}
