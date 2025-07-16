package vip.xiaonuo.erp.modular.erpbasicproduct.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ErpBasicProductCategoryDTO {

    /** 产品属性 */
    @Schema(description = "产品属性")
    private String attribute;

    /** 产品类型 */
    @Schema(description = "产品类型")
    private String type;
}
