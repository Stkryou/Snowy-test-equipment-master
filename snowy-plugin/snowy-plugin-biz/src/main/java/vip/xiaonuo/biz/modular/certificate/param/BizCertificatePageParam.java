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
package vip.xiaonuo.biz.modular.certificate.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 证件信息 查询参数
 *
 * @author yong
 * @date  2025/02/28 11:03
 **/
@Getter
@Setter
public class BizCertificatePageParam {

    /** 当前页 */
    @Schema(description = "当前页码")
    private Integer current;

    /** 每页条数 */
    @Schema(description = "每页条数")
    private Integer size;

    /** 排序字段 */
    @Schema(description = "排序字段，字段驼峰名称，如：userName")
    private String sortField;

    /** 排序方式 */
    @Schema(description = "排序方式，升序：ASCEND；降序：DESCEND")
    private String sortOrder;

    /** 关键词 */
    @Schema(description = "关键词")
    private String searchKey;

    /** 证件拥有者 */
    @Schema(description = "证件拥有者")
    private String certificateOwner;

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

    /** 0：空闲  1：非空闲 */
    @Schema(description = "0：空闲  1：非空闲")
    private Boolean certificateStatus;

}
