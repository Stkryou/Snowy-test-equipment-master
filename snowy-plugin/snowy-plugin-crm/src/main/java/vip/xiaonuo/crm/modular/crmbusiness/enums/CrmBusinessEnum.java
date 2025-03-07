/*
 * Copyright [2022] [https://www.xiaonuo.vip]
 *
 * Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：
 *
 * 1.请不要删除和修改根目录下的LICENSE文件。
 * 2.请不要删除和修改Snowy源码头部的版权声明。
 * 3.本项目代码可免费商业使用，商业使用请保留源码和相关描述文件的项目出处，作者声明等。
 * 4.分发源码时候，请注明软件出处 https://www.xiaonuo.vip
 * 5.不可二次分发开源参与同类竞品，如有想法可联系团队xiaonuobase@qq.com商议合作。
 * 6.若您的项目无法满足以上几点，需要更多功能代码，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.crm.modular.crmbusiness.enums;

import lombok.Getter;

/**
 * 商机管理枚举
 *
 * @author wsx
 * @date  2025/02/22 19:21
 **/
@Getter
public enum CrmBusinessEnum {

    /** 需求确认 */
    DEMAND_CONFIRM(0, "需求确认"),
    /** 方案确认 */
    SCHEME_CONFIRM(1, "方案确认"),
    /** 价格确认 */
    PRICE_CONFIRM(2, "价格确认"),
    /** 赢单 */
    SIGN_ORDER(3, "赢单"),
    /** 输单 */
    LOSE_ORDER(4, "输单");



    private final Integer status;
    private final String value;

    CrmBusinessEnum(Integer status,String value) {
        this.status = status;
        this.value = value;
    }
}
