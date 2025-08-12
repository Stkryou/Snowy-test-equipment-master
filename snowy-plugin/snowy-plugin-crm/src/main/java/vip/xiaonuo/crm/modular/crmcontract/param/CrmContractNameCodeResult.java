package vip.xiaonuo.crm.modular.crmcontract.param;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CrmContractNameCodeResult {
    /** 合同编号 */
    @Schema(description = "合同编号")
    private String contractNumber;

    /** 合同名称 */
    @Schema(description = "合同名称")
    private String contractName;
}
