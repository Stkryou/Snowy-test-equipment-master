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
package vip.xiaonuo.wms.modular.outwardreceiptdetail.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fhs.core.trans.anno.Trans;
import com.fhs.core.trans.constant.TransType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;
import vip.xiaonuo.wms.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.wms.modular.stockremain.entity.StockRemain;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 出库单明细实体
 *
 * @author yong
 * @date  2025/02/22 16:01
 **/
@Getter
@Setter
@TableName("BIZ_WMS_OUTWARD_RECEIPT_DETAIL")
public class OutwardReceiptDetail extends CommonEntity {

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 出库单ID */
    @Schema(description = "出库单ID")
    private String billId;

    /** 物料ID */
    @Schema(description = "物料ID")
    @Trans(type = TransType.SIMPLE,target = WmsMaterial.class,fields = {"materialCode", "materialName","materialUnit","materialSpecification"})
    private String materialId;

    /** 数量 */
    @Schema(description = "数量")
    private Integer qty;

    /** 单价 */
    @Schema(description = "单价")
    private BigDecimal price;


    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 库存Id */
    @Schema(description = "库存Id")
    @Trans(type = TransType.SIMPLE,target = StockRemain.class,fields = {"strInDate"})
    private String stockRemainId;
}
