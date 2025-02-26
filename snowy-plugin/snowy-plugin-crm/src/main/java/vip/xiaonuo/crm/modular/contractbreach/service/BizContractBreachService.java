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
package vip.xiaonuo.crm.modular.contractbreach.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.contractbreach.entity.BizContractBreach;
import vip.xiaonuo.crm.modular.contractbreach.param.BizContractBreachAddParam;
import vip.xiaonuo.crm.modular.contractbreach.param.BizContractBreachEditParam;
import vip.xiaonuo.crm.modular.contractbreach.param.BizContractBreachIdParam;
import vip.xiaonuo.crm.modular.contractbreach.param.BizContractBreachPageParam;

import java.util.List;

/**
 * 合同违约Service接口
 *
 * @author yjy
 * @date  2025/02/26 11:11
 **/
public interface BizContractBreachService extends IService<BizContractBreach> {

    /**
     * 获取合同违约分页
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    Page<BizContractBreach> page(BizContractBreachPageParam bizContractBreachPageParam);

    /**
     * 添加合同违约
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    void add(BizContractBreachAddParam bizContractBreachAddParam);

    /**
     * 编辑合同违约
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    void edit(BizContractBreachEditParam bizContractBreachEditParam);

    /**
     * 删除合同违约
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    void delete(List<BizContractBreachIdParam> bizContractBreachIdParamList);

    /**
     * 获取合同违约详情
     *
     * @author yjy
     * @date  2025/02/26 11:11
     */
    BizContractBreach detail(BizContractBreachIdParam bizContractBreachIdParam);

    /**
     * 获取合同违约详情
     *
     * @author yjy
     * @date  2025/02/26 11:11
     **/
    BizContractBreach queryEntity(String id);

}
