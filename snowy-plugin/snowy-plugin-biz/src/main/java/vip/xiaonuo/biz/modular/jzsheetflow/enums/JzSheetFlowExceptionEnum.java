package vip.xiaonuo.biz.modular.jzsheetflow.enums;


/**
 * 流水号生成
 *
 * @author y.j
 * @date 2023-06-02 16:02:07
 */
public enum JzSheetFlowExceptionEnum  {
    /**
     * 数据不存在
     */
    NOT_EXIST(1, "此数据不存在");
    private final Integer code;
    private final String message;
        JzSheetFlowExceptionEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
    public Integer getCode() {
        return code;
    }
    public String getMessage() {
        return message;
    }
}
