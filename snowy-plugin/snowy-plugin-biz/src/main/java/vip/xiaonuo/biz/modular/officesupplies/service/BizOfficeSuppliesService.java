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
package vip.xiaonuo.biz.modular.officesupplies.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.officesupplies.entity.BizOfficeSupplies;
import vip.xiaonuo.biz.modular.officesupplies.param.*;

import java.util.List;

/**
 * 办公用品Service接口
 *
 * @author wsx
 * @date  2025/01/23 11:41
 **/
public interface BizOfficeSuppliesService extends IService<BizOfficeSupplies> {

    /**
     * 获取办公用品分页
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    Page<BizOfficeSupplies> page(BizOfficeSuppliesPageParam bizOfficeSuppliesPageParam);

    /**
     * 添加办公用品
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    void add(BizOfficeSuppliesAddParam bizOfficeSuppliesAddParam);

    /**
     * 编辑办公用品
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    void edit(BizOfficeSuppliesEditParam bizOfficeSuppliesEditParam);

    /**
     * 删除办公用品
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    void delete(List<BizOfficeSuppliesIdParam> bizOfficeSuppliesIdParamList);

    /**
     * 获取办公用品详情
     *
     * @author wsx
     * @date  2025/01/23 11:41
     */
    BizOfficeSupplies detail(BizOfficeSuppliesIdParam bizOfficeSuppliesIdParam);

    /**
     * 获取办公用品详情
     *
     * @author wsx
     * @date  2025/01/23 11:41
     **/
    BizOfficeSupplies queryEntity(String id);

    /**
     * 操作库存（0：出库 1:入库）
     */
    void operateStock(String id, Integer operateType, Integer operateNum);

    List<BizOfficeSupplies> list(BizOfficeSuppliesListParam bizOfficeSuppliesListParam);
}
