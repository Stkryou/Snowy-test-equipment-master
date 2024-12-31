package vip.xiaonuo.biz.modular.jzsheetflow.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import vip.xiaonuo.biz.modular.jzsheetflow.entity.JzSheetFlow;

/**
 * 流水号生成
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
 */
public interface JzSheetFlowMapper extends BaseMapper<JzSheetFlow> {
    String getBillNum(String sheetName);
    String getNextTaskCode(String sheetName);

}
