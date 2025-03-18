package vip.xiaonuo.common.util;

import java.util.function.Function;

public class FieldHandler<T> {
    private final String fieldName;   // 字段名（表头）
    private final Function<T, Object> valueExtractor; // 字段值提取逻辑

    public FieldHandler(String fieldName, Function<T, Object> valueExtractor) {
        this.fieldName = fieldName;
        this.valueExtractor = valueExtractor;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Function<T, Object> getValueExtractor() {
        return valueExtractor;
    }
}
