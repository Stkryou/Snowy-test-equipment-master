package vip.xiaonuo.biz.modular.jzsheetflow.service;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.jzsheetflow.entity.JzSheetFlow;
import vip.xiaonuo.biz.modular.jzsheetflow.param.JzSheetFlowParam;

import java.util.List;
/**
 * 流水号生成service接口
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
 */
public interface JzSheetFlowService extends IService<JzSheetFlow> {
    /**
     * 查询流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
    Page<JzSheetFlow> page(JzSheetFlowParam jzSheetFlowParam);
    /**
     * 流水号生成列表
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
    List<JzSheetFlow> list(JzSheetFlowParam jzSheetFlowParam);
    /**
     * 添加流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
    void add(JzSheetFlowParam jzSheetFlowParam);
    /**
     * 删除流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
    void delete(List<JzSheetFlowParam> jzSheetFlowParamList);
    /**
     * 编辑流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
    void edit(JzSheetFlowParam jzSheetFlowParam);
    /**
     * 查看流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
     JzSheetFlow detail(JzSheetFlowParam jzSheetFlowParam);
    /**
     * 导出流水号生成
     *
     * @author y.j
     * @date 2023-06-02 16:02:07
     */
//     void export(JzSheetFlowParam jzSheetFlowParam);

    /**
     * 获取流水号生成
     * @param sheetName
     * @return
     */
     String getBillNum(String sheetName);

    /**
     * 获取Wcs任务号  例子: 202306020000001
     * @param sheetName
     * @return
     */
     String getNextTaskCode(String sheetName);
}
