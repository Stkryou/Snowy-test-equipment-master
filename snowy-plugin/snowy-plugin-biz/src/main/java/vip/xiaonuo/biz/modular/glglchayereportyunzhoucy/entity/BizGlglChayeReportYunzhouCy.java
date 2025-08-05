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
package vip.xiaonuo.biz.modular.glglchayereportyunzhoucy.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 质量管理-云州茶业检验报告实体
 *
 * @author gouyu
 * @date  2025/07/28 17:30
 **/
@Getter
@Setter
@TableName("biz_glgl_chaye_report_yunzhou_cy")
public class BizGlglChayeReportYunzhouCy {

    /** 备注 */
    @Schema(description = "备注")
    private String bz;

    /** 粉末判定 */
    @Schema(description = "粉末判定")
    private String fmpd;

    /** 粉末结果 */
    @Schema(description = "粉末结果")
    private String fmjg;

    /** 水分判定 */
    @Schema(description = "水分判定")
    private String sfpd;

    /** 水分结果 */
    @Schema(description = "水分结果")
    private String sfjg;

    /** 叶底判定 */
    @Schema(description = "叶底判定")
    private String ydpd;

    /** 叶底结果 */
    @Schema(description = "叶底结果")
    private String ydjg;

    /** 滋味判定 */
    @Schema(description = "滋味判定")
    private String zwpd;

    /** 滋味结果 */
    @Schema(description = "滋味结果")
    private String zwjg;

    /** 香气判定 */
    @Schema(description = "香气判定")
    private String xqpd;

    /** 香气结果 */
    @Schema(description = "香气结果")
    private String xqjg;

    /** 汤色判定 */
    @Schema(description = "汤色判定")
    private String tsPd;

    /** 汤色结果 */
    @Schema(description = "汤色结果")
    private String tsJg;

    /** 色泽判定 */
    @Schema(description = "色泽判定")
    private String szpd;

    /** 色泽结果 */
    @Schema(description = "色泽结果")
    private String szjg;

    /** 整碎判定 */
    @Schema(description = "整碎判定")
    private String zspd;

    /** 整碎结果 */
    @Schema(description = "整碎结果")
    private String zsjg;

    /** 条索判定 */
    @Schema(description = "条索判定")
    private String tspd;

    /** 条索结果 */
    @Schema(description = "条索结果")
    private String tsjg;

    /** 检验结果 */
    @Schema(description = "检验结果")
    private String jyjl;

    /** 检验日期 */
    @Schema(description = "检验日期")
    private Date jyrq;

    /** 生产日期 */
    @Schema(description = "生产日期")
    private Date scrq;

    /** 质量等级 */
    @Schema(description = "质量等级")
    private String zldj;

    /** 批量（KG） */
    @Schema(description = "批量（KG）")
    private String pl;

    /** 产品批号 */
    @Schema(description = "产品批号")
    private String cpph;

    /** 产品名称 */
    @Schema(description = "产品名称")
    private String cpmc;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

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

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;
}
