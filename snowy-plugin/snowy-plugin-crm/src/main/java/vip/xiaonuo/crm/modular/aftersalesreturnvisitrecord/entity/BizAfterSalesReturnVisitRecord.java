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
package vip.xiaonuo.crm.modular.aftersalesreturnvisitrecord.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.crm.modular.aftersalesreturnvisitplan.entity.BizAfterSalesReturnVisitPlan;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 售后管理-回访记录实体
 *
 * @author wsx
 * @date  2025/07/24 16:30
 **/
@Getter
@Setter
@TableName("biz_after_sales_return_visit_record")
public class BizAfterSalesReturnVisitRecord extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 计划Id */
    @Schema(description = "计划Id")
    @Trans(type = TransType.SIMPLE,target =  BizAfterSalesReturnVisitPlan.class, fields = "planNo")
    private String planId;

    /** 回访时间 */
    @Schema(description = "回访时间")
    private Date visitTime;

    /** 联系方式 */
    @Schema(description = "联系方式")
    private String contactWay;

    /** 反馈内容 */
    @Schema(description = "反馈内容")
    private String customerFeedback;

    /** 满意度 */
    @Schema(description = "满意度")
    private Integer satisfaction;

    /** 问题描述 */
    @Schema(description = "问题描述")
    private String problemDesc;

    /** 处理建议 */
    @Schema(description = "处理建议")
    private String handlingSuggestion;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

}
