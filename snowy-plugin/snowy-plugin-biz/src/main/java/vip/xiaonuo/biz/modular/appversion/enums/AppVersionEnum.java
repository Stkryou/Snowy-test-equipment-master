
package vip.xiaonuo.biz.modular.appversion.enums;

import lombok.Getter;

/**
 * APP版本表枚举
 *
 * @author yong
 * @date  2024/10/04 14:12
 **/
@Getter
public enum AppVersionEnum {

    /** 测试 */
    TEST("TEST");

    private final String value;

    AppVersionEnum(String value) {
        this.value = value;
    }
}
