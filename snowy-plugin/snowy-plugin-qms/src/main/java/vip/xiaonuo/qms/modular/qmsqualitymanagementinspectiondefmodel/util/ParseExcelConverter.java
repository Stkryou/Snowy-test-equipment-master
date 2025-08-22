package vip.xiaonuo.qms.modular.qmsqualitymanagementinspectiondefmodel.util;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;

import java.math.BigDecimal;

public class ParseExcelConverter implements Converter<Double> {
    @Override
    public Class<?> supportJavaTypeKey() {
        return Double.class;
    }

    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        // 写出时按数字类型处理
        return CellDataTypeEnum.NUMBER;
    }

    @Override
    public Double convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
        if (cellData == null || cellData.getType() == null) {
            return null;
        }
        CellDataTypeEnum type = cellData.getType();
        try {
            switch (type) {
                case NUMBER:
                    if (cellData.getNumberValue() != null) {
                        return cellData.getNumberValue().doubleValue();
                    }
                    break;
                case STRING:
                    String stringValue = cellData.getStringValue();
                    if (stringValue == null) {
                        return null;
                    }
                    // 去除空格与千分位分隔符
                    String normalized = stringValue.trim().replace(",", "");
                    if (normalized.isEmpty()) {
                        return null;
                    }
                    return Double.parseDouble(normalized);
                case BOOLEAN:
                    return cellData.getBooleanValue() != null && cellData.getBooleanValue() ? 1D : 0D;
                default:
                    // 处理其他类型，包括公式等
                    // 优先取数值结果，否则尝试按字符串解析
                    if (cellData.getNumberValue() != null) {
                        return cellData.getNumberValue().doubleValue();
                    }
                    String defaultStr = cellData.getStringValue();
                    if (defaultStr != null) {
                        String normalizedDefault = defaultStr.trim().replace(",", "");
                        if (!normalizedDefault.isEmpty()) {
                            return Double.parseDouble(normalizedDefault);
                        }
                    }
                    break;
            }
        } catch (NumberFormatException e) {
            System.out.println("数据转换错误：" + cellData);
            return null;
        }
        return null;
    }

    @Override
    public WriteCellData<?> convertToExcelData(Double value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) throws Exception {
        if (value == null) {
            return new WriteCellData<>("");
        }
        return new WriteCellData<>(new BigDecimal(value.toString()));
    }
}
