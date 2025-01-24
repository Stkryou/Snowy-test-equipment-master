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
package vip.xiaonuo.biz.modular.officesuppliesadd.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.officesuppliesadd.entity.BizOfficeSuppliesAdd;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddAddParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddEditParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddIdParam;
import vip.xiaonuo.biz.modular.officesuppliesadd.param.BizOfficeSuppliesAddPageParam;

import java.util.List;

/**
 * 办公用品入库Service接口
 *
 * @author wsx
 * @date  2025/01/23 11:43
 **/
public interface BizOfficeSuppliesAddService extends IService<BizOfficeSuppliesAdd> {

    /**
     * 获取办公用品入库分页
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    Page<BizOfficeSuppliesAdd> page(BizOfficeSuppliesAddPageParam bizOfficeSuppliesAddPageParam);

    /**
     * 添加办公用品入库
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    void add(BizOfficeSuppliesAddAddParam bizOfficeSuppliesAddAddParam);

    /**
     * 编辑办公用品入库
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    void edit(BizOfficeSuppliesAddEditParam bizOfficeSuppliesAddEditParam);

    /**
     * 删除办公用品入库
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    void delete(List<BizOfficeSuppliesAddIdParam> bizOfficeSuppliesAddIdParamList);

    /**
     * 获取办公用品入库详情
     *
     * @author wsx
     * @date  2025/01/23 11:43
     */
    BizOfficeSuppliesAdd detail(BizOfficeSuppliesAddIdParam bizOfficeSuppliesAddIdParam);

    /**
     * 获取办公用品入库详情
     *
     * @author wsx
     * @date  2025/01/23 11:43
     **/
    BizOfficeSuppliesAdd queryEntity(String id);

}
