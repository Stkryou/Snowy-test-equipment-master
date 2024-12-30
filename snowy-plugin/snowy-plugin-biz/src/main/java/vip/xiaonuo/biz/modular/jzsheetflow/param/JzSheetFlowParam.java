package vip.xiaonuo.biz.modular.jzsheetflow.param;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import javax.validation.constraints.NotNull;
import vip.xiaonuo.common.pojo.CommonEntity;

/**
* 流水号生成参数类
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
*/
@Data
public class JzSheetFlowParam extends CommonEntity {
    /**
     * 
     */
    @NotNull(message = "不能为空，请检查id参数")
    @Schema(description = "")
    private Integer id;
    /**
     * 
     */
    @NotBlank(message = "不能为空，请检查sheetName参数")
    @Schema(description ="")
    private String sheetName;
    /**
     * 
     */
    @NotBlank(message = "不能为空，请检查dateFlow参数")
    @Schema(description ="")
    private String dateFlow;
    /**
     * 
     */
    @NotNull(message = "不能为空，请检查serialNumber参数")
    @Schema(description ="")
    private Integer serialNumber;
}
