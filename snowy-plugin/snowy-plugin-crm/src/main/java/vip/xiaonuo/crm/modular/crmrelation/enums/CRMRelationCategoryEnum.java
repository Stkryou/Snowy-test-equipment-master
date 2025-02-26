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
package vip.xiaonuo.crm.modular.crmrelation.enums;

import lombok.Getter;

/**
 * 关系分类枚举
 *
 * @author xuyuxiang
 * @date 2022/4/21 19:56
 **/
@Getter
public enum CRMRelationCategoryEnum {

    /** 车辆登记附件 */
    BIZ_CAR_REGISTER_FILE("BIZ_CAR_REGISTER_FILE"),
    /** 会议参会用户 */
    BIZ_MEETING_ORDER_USER("BIZ_MEETING_ORDER_USER"),
    /** 文件分类用户权限 */
    BIZ_FILE_CATEGORY_USER("BIZ_FILE_CATEGORY_USER"),
    /** 工单附件 */
    BIZ_ORDER_CATEGORY_CUSTOMER("BIZ_ORDER_CATEGORY_CUSTOMER"),
    /** 合同附件 */
    BIZ_CONTRACT_CATEGORY_CUSTOMER("BIZ_CONTRACT_CATEGORY_CUSTOMER"),

    /** 项目附件 */
    BIZ_PROJECT_ATTCHMENT("BIZ_PROJECT_ATTCHMENT"),

    /** 项目成员 */
    BIZ_PROJECT_MEMBERS("BIZ_PROJECT_MEMBERS"),

    /** 合同违约 */
    BIZ_CONTRACT_BREACH("BIZ_CONTRACT_BREACH"),

    /** 采购合同发票 */
    BIZ_PURCHASE_CONTRACT_INVOICE("BIZ_PURCHASE_CONTRACT_INVOICE");

    private final String value;

    CRMRelationCategoryEnum(String value) {
        this.value = value;
    }
}
