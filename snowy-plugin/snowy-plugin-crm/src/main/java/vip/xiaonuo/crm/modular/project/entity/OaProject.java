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
package vip.xiaonuo.crm.modular.project.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.crm.modular.oafile.entity.BizOAFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 项目信息表实体
 *
 * @author yong
 * @date  2025/02/26 09:43
 **/
@Getter
@Setter
@TableName("BIZ_OA_PROJECT")
public class OaProject extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 项目名称 */
    @Schema(description = "项目名称")
    private String projectName;

    /** 项目编码 */
    @Schema(description = "项目编码")
    private String projectCode;

    /** 项目类型 */
    @Schema(description = "项目类型")
    private String projectType;

    /** 项目来源 */
    @Schema(description = "项目来源")
    private String projectSource;

    /** 重要程度 */
    @Schema(description = "重要程度")
    private String importanceLevel;

    /** 项目状态 */
    @Schema(description = "项目状态")
    private String projectStatus;

    /** 项目负责人 */
    @Schema(description = "项目负责人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "projectLeader", ref = "projectLeaderName")
    private String projectLeader;

    /** 项目负责人 */
    @Schema(description = "项目负责人")
    @TableField(exist = false)
    private String projectLeaderName;

    /** 备注 */
    @Schema(description = "备注")
    private String notes;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 附件 */
    @Schema(description = "附件")
    @TableField(exist = false)
    private List<BizOAFile> attchment;

    /** 项目成员 */
    @Schema(description = "项目成员")
    @TableField(exist = false)
    private List<String> members;
}
