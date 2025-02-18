package vip.xiaonuo.biz.modular.worklog.vo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import com.fhs.core.trans.vo.TransPojo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * \* Created with IntelliJ IDEA.
 * \* User: Landy
 * \* Date: 2025/2/16
 * \* Time: 15:56
 * \* To change this template use File | Settings | File Templates.
 * \* Description:
 * \
 */
@Setter
@Getter
public class BizWorkLogSummaryVO implements TransPojo {
    @Schema(description = "id")
    private String id;
    /** 创建人 */
    @Schema(description = "创建人")
    @Trans(type = TransType.RPC, targetClassName = "vip.xiaonuo.sys.modular.user.entity.SysUser", fields = "name", alias = "createUser", ref = "createUserName")
    private String createUser;

    /** 创建人名称 */
    @Schema(description = "创建人名称")
    private String createUserName;

    /** 星期 */
    @Schema(description = "星期")
    private List<Week> week;
    @Setter
    @Getter
    public static class Week{
        private Integer week;
        private String am;
        private String pm;
    }
}
