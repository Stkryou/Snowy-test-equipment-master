package vip.xiaonuo.biz.modular.plantask.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.biz.modular.org.entity.BizOrg;
import vip.xiaonuo.biz.modular.user.entity.BizUser;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/2/16
 * \* Time: 18:34
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */
@Getter
@Setter
public class BizPlanTaskSummaryVO implements TransPojo {

    /** id */
    @Schema(description = "id")
    private String id;

    /** 创建人 */
    @Schema(description = "创建人")
    @TableField(fill = FieldFill.INSERT)
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "createUser", ref = "createUserName")
    private String createUser;

    /** 创建人名称 */
    @Schema(description = "创建人名称")
    private String createUserName;

    /** 部门 */
    @Schema(description = "部门")
    @Trans(type = TransType.SIMPLE, target = BizOrg.class, fields = "name",ref = "orgName")
    private String orgId;

    /** 计划类型 */
    @Schema(description = "计划类型")
    private String planType;

    /** 计划内容 */
    @Schema(description = "计划内容")
    private String planContent;

    /** 总结 */
    @Schema(description = "总结")
    private String sumUp;

    /** 部门名称 */
    @Schema(description = "部门名称")
    private String orgName;

}
