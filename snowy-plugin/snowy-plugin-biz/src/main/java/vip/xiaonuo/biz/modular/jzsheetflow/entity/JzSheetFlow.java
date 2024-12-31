package vip.xiaonuo.biz.modular.jzsheetflow.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import vip.xiaonuo.common.pojo.CommonEntity;

/**
 * 流水号生成
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("jz_sheet_flow")
public class JzSheetFlow extends CommonEntity {
    /**
     * 
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description = " ")
    private Integer id;
    /**
     * 
     */
    @Excel(name = "")
    @Schema(description = "")
    private String sheetName;
    /**
     * 
     */
    @Excel(name = "")
    @Schema(description = "")
    private String dateFlow;
    /**
     * 
     */
    @Excel(name = "")
    @Schema(description = "")
    private Integer serialNumber;
}
