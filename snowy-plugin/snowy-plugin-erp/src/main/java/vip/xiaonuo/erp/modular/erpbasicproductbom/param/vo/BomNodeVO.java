package vip.xiaonuo.erp.modular.erpbasicproductbom.param.vo;

import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.erp.modular.erpbasicproduct.entity.ErpBasicProduct;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BomNodeVO {
    /**
     * 当前节点对应的产品信息
     */
    private ErpBasicProduct product;

    /**
     * 组件在产品中的数量
     */
    private BigDecimal quantity;

    /**
     * 子组件列表（构成树形结构）
     */
    private List<BomNodeVO> children;

    // 可选扩展字段
    private String processName; // 工序名称
    private Integer level;     // BOM层级
}
