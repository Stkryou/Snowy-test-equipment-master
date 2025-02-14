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
package vip.xiaonuo.biz.modular.addressbook.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.addressbook.entity.BizAddressBook;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookAddParam;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookEditParam;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookIdParam;
import vip.xiaonuo.biz.modular.addressbook.param.BizAddressBookPageParam;

import java.util.List;

/**
 * 外部通讯录Service接口
 *
 * @author wsx
 * @date  2025/02/12 16:48
 **/
public interface BizAddressBookService extends IService<BizAddressBook> {

    /**
     * 获取外部通讯录分页
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    Page<BizAddressBook> page(BizAddressBookPageParam bizAddressBookPageParam);

    /**
     * 添加外部通讯录
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    void add(BizAddressBookAddParam bizAddressBookAddParam);

    /**
     * 编辑外部通讯录
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    void edit(BizAddressBookEditParam bizAddressBookEditParam);

    /**
     * 删除外部通讯录
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    void delete(List<BizAddressBookIdParam> bizAddressBookIdParamList);

    /**
     * 获取外部通讯录详情
     *
     * @author wsx
     * @date  2025/02/12 16:48
     */
    BizAddressBook detail(BizAddressBookIdParam bizAddressBookIdParam);

    /**
     * 获取外部通讯录详情
     *
     * @author wsx
     * @date  2025/02/12 16:48
     **/
    BizAddressBook queryEntity(String id);

}
