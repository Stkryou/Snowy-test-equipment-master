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
package vip.xiaonuo.flw.modular.agent.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.util.Date;

/**
 * 流程委托实体
 *
 * @author yubaoshan
 * @date  2024/07/26 22:26
 **/
@Getter
@Setter
@TableName("ACT_EXT_AGENT")
public class FlwAgent extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 委托人 */
    @Schema(description = "委托人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "principalUser", ref = "principalUserName")
    private String principalUser;

    /** 委托人名称 */
    @Schema(description = "委托人名称")
    @TableField(exist = false)
    private String principalUserName;

    /** 受托人 */
    @Schema(description = "受托人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "agentUser", ref = "agentUserName")
    private String agentUser;

    /** 受托人名称 */
    @Schema(description = "受托人名称")
    @TableField(exist = false)
    private String agentUserName;

    /** 委托流程 */
    @Schema(description = "委托流程")
    private String process;

    /** 开始时间 */
    @Schema(description = "开始时间")
    private Date startTime;

    /** 结束时间 */
    @Schema(description = "结束时间")
    private Date endTime;

    /** 原因 */
    @Schema(description = "原因")
    private String cause;

    /** 委托状态 */
    @Schema(description = "委托状态")
    @TableField(exist = false)
    private String status;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;
}
