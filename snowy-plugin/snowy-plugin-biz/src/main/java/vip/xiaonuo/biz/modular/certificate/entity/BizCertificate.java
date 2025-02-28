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
package vip.xiaonuo.biz.modular.certificate.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 证件信息 实体
 *
 * @author yong
 * @date  2025/02/28 11:03
 **/
@Getter
@Setter
@TableName("BIZ_CERTIFICATE")
public class BizCertificate extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 证件拥有者 */
    @Schema(description = "证件拥有者")
    @Trans(type = TransType.SIMPLE, target = BizUser.class, fields = "name", alias = "certificateOwner", ref = "certificateOwnerName")
    private String certificateOwner;

    /** 证件拥有者姓名 */
    @Schema(description = "证件拥有者姓名")
    @TableField(exist = false)
    private String certificateOwnerName;

    /** 证件名称 */
    @Schema(description = "证件名称")
    private String certificateName;

    /** 证件类型 */
    @Schema(description = "证件类型")
    private String certificateType;

    /** 发证单位 */
    @Schema(description = "发证单位")
    private String issueUnit;

    /** 证书编号 */
    @Schema(description = "证书编号")
    private String certificateNumber;

    /** 发证日期 */
    @Schema(description = "发证日期")
    private Date certificateRegistrationDate;

    /** 0：空闲  1：非空闲 */
    @Schema(description = "0：空闲  1：非空闲")
    private Boolean certificateStatus;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 合同附件 */
    @Schema(description = "合同附件")
    @TableField(exist = false)
    private List<BizOAFile> attachment;
}
