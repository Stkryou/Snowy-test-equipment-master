package vip.xiaonuo.erp.modular.erpproductproductplan.util;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.enums.CellExtraTypeEnum;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.metadata.CellExtra;
import lombok.AllArgsConstructor;
import lombok.Data;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.erp.modular.erpproductproductplan.param.ErpProductProductPlanAddParam;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ParseExcelListener<T> extends AnalysisEventListener<T> {

    // 缓存已解析的行数据（行索引 -> 数据对象）
    private final Map<Integer, T> rowCache = new ConcurrentHashMap<>();

    // 存储合并单元格范围信息
    private final List<MergeRange> mergeRanges = new ArrayList<>();

    @Override
    public void invoke(T data, AnalysisContext context) {
        try {
//            if (data instanceof ErpProductProductPlanAddParam) {
//                ErpProductProductPlanAddParam itemData = (ErpProductProductPlanAddParam) data;
//                // 检查 limitUp 和 limitDown 是否合法
//                if (itemData.getLimitUp() == null) {
//                    itemData.setLimitUp(0.0); // 默认值
//                }
//                if (itemData.getLimitDown() == null) {
//                    itemData.setLimitDown(0.0); // 默认值
//                }
//            }
//            //将当行数据存入缓存
//            rowCache.put(context.readRowHolder().getRowIndex(), data);
        } catch (Exception e) {
            throw new CommonException("解析第 {} 行数据失败: {}", context.readRowHolder().getRowIndex(), e.getMessage());
        }
    }

    @Override
    public void extra(CellExtra extra, AnalysisContext context) {
        // 捕获合并单元格事件
        if (extra.getType() == CellExtraTypeEnum.MERGE) {
            mergeRanges.add(new MergeRange(
                    extra.getFirstRowIndex(),
                    extra.getLastRowIndex(),
                    extra.getFirstColumnIndex(),
                    extra.getLastColumnIndex()
            ));
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 所有数据解析完成后，统一处理合并单元格
        for (MergeRange range : mergeRanges) {
            // 获取合并区域的首行数据
            T firstRowData = rowCache.get(range.firstRow);

            if (firstRowData == null) {
                continue; // 如果首行数据不存在则跳过
            }

            // 遍历合并区域的所有行（从首行+1开始）
            for (int rowIndex = range.firstRow + 1; rowIndex <= range.lastRow; rowIndex++) {
                T targetData = rowCache.get(rowIndex);
                if (targetData != null) {
                    // 复制合并字段的值
                    copyFieldValue(targetData, firstRowData, range.firstColumn);
                }
            }
        }

        // 清理缓存
        rowCache.clear();
        mergeRanges.clear();
    }

    //------------------- 工具方法 -------------------//
    /**
     * 反射复制字段值
     * @param target    目标对象（当前行）
     * @param source    源对象（合并首行）
     * @param column    合并列索引
     */
    private void copyFieldValue(T target, T source, int column) {
        try {
            // 根据列索引获取字段名（需与实际Excel列对应）
            String fieldName = getFieldNameByColumn(column, source.getClass());
            if (fieldName == null) return;

            // 获取字段并复制值
            Field field = source.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            Object value = field.get(source);
            field.set(target, value);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据列索引映射字段名（需根据实际Excel列调整）
     */
    private String getFieldNameByColumn(int columnIndex, Class<?> clazz) {
        // 如果是ErpProductProductPlanAddParam类型
        if (ErpProductProductPlanAddParam.class.isAssignableFrom(clazz)) {
            switch (columnIndex) {
                case 0: return "planNumber";       // 第0列 -> 生产计划编号
                case 1: return "saleOrderId";     // 第1列 -> 销售订单ID
                case 2: return "saleOrderName";   // 第2列 -> 销售订单名称
                case 3: return "number";         // 第3列 -> 客户编号
                case 4: return "startDate";       // 第4列 -> 计划开始日期
                case 5: return "endDate";         // 第5列 -> 计划完工日期
                case 6: return "stockId";         // 第6列 -> 领料仓库
                // 其他列...
                default: return null;
            }
        }
        // 可以在这里添加其他类型的字段映射
        return null;
    }

    // 合并单元格范围信息类
    @Data
    @AllArgsConstructor
    private static class MergeRange {
        private int firstRow;
        private int lastRow;
        private int firstColumn;
        private int lastColumn;
    }
}
