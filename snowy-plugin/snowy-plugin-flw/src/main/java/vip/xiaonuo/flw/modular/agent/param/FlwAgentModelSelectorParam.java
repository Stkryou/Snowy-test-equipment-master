package vip.xiaonuo.flw.modular.agent.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 用户模型选择器参数
 *
 * @author yubaoshan
 * @date  2024/07/26 22:26
 */
@Getter
@Setter
public class FlwAgentModelSelectorParam {

    /** 分类 */
    @Schema(description = "分类")
    private String category;

    /** 模型关键词 */
    @Schema(description = "模型关键词")
    private String searchKey;
}
