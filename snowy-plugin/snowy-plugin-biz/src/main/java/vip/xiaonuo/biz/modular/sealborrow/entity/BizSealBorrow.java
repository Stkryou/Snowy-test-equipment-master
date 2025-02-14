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
package vip.xiaonuo.biz.modular.sealborrow.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.seal.entity.BizSeal;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 印章借用实体
 *
 * @author wsx
 * @date  2025/01/24 14:41
 **/
@Getter
@Setter
@TableName("BIZ_SEAL_BORROW")
public class BizSealBorrow extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 印章ID */
    @Schema(description = "印章ID")
    @Trans(type = TransType.SIMPLE, target = BizSeal.class, fields = "sealName", alias = "sealId", ref = "sealName")
    private String sealId;

    /** 印章名称 */
    @Schema(description = "印章名称")
    @TableField(exist = false)
    private String sealName;

    /** 借用人ID */
    @Schema(description = "借用人ID")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "borrowId", ref = "borrowName")
    private String borrowId;

    /** 借用人名称 */
    @Schema(description = "借用人名称")
    @TableField(exist = false)
    private String borrowName;

    /** 备注 */
    @Schema(description = "备注")
    private String remake;

    /** 借用时间 */
    @Schema(description = "借用时间")
    private Date borrowTime;

    /** 归还时间 */
    @Schema(description = "归还时间")
    private Date returnTime;

    /** 备注 */
    @Schema(description = "备注")
    private String remark;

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
