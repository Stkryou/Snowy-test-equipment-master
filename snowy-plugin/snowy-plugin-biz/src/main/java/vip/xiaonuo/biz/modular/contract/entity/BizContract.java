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
package vip.xiaonuo.biz.modular.contract.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.oafile.entity.BizOAFile;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 合同管理实体
 *
 * @author wsx
 * @date  2025/02/12 14:45
 **/
@Getter
@Setter
@TableName("BIZ_CONTRACT")
public class BizContract extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 用户ID */
    @Schema(description = "用户ID")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "userId", ref = "userName")
    private String userId;

    /** 用户名称 */
    @Schema(description = "用户名称")
    @TableField(exist = false)
    private String userName;

    /** 人员类型 */
    @Schema(description = "人员类型")
    private String userType;

    /** 合同类型 */
    @Schema(description = "合同类型")
    private String contractType;

    /** 签订时间 */
    @Schema(description = "签订时间")
    private Date signTime;

    /** 到其是否提醒(0:关闭 1:开启) */
    @Schema(description = "到其是否提醒(0:关闭 1:开启)")
    private Integer expirationReminder;

    /** 合同生效时间 */
    @Schema(description = "合同生效时间")
    private Date contractStartTime;

    /** 合同结束时间 */
    @Schema(description = "合同结束时间")
    private Date contractEndTime;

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

    @TableField(exist = false)
    private List<BizOAFile> contractUrl;



}
