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
package vip.xiaonuo.crm.modular.aftersalescomplaint.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 客户投诉实体
 *
 * @author yong
 * @date  2025/07/24 15:15
 **/
@Getter
@Setter
@TableName("biz_after_sales_complaint")
public class AfterSalesComplaint extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 产品型号 */
    @Schema(description = "产品型号")
    private String productLine;

    /** 区域 */
    @Schema(description = "区域")
    private String region;

    /** 产品型号 */
    @Schema(description = "产品型号")
    private String productInfo;

    /** 问题描述 */
    @Schema(description = "问题描述")
    private String content;

    /** 跟进状况 */
    @Schema(description = "跟进状况")
    private String followStatus;

    /** 原因 */
    @Schema(description = "原因")
    private String reason;

    /** 改善对策 */
    @Schema(description = "改善对策")
    private String correctiveAction;

    /** 负责人 */
    @Schema(description = "负责人")
    private String superintendent;

    /** 状态 */
    @Schema(description = "状态")
    private Integer status;

    /** 关闭时间 */
    @Schema(description = "关闭时间")
    private Date closedDate;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;
}
