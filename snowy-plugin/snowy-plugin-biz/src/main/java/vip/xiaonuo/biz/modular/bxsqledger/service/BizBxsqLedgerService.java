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
package vip.xiaonuo.biz.modular.bxsqledger.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.bxsqledger.entity.BizBxsqLedger;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerAddParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerEditParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerIdParam;
import vip.xiaonuo.biz.modular.bxsqledger.param.BizBxsqLedgerPageParam;

import java.util.List;

/**
 * 报销台账Service接口
 *
 * @author anran
 * @date  2025/08/28 10:53
 **/
public interface BizBxsqLedgerService extends IService<BizBxsqLedger> {

    /**
     * 获取报销台账分页
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    Page<BizBxsqLedger> page(BizBxsqLedgerPageParam bizBxsqLedgerPageParam);

    /**
     * 添加报销台账
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    void add(BizBxsqLedgerAddParam bizBxsqLedgerAddParam);

    /**
     * 编辑报销台账
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    void edit(BizBxsqLedgerEditParam bizBxsqLedgerEditParam);

    /**
     * 删除报销台账
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    void delete(List<BizBxsqLedgerIdParam> bizBxsqLedgerIdParamList);

    /**
     * 获取报销台账详情
     *
     * @author anran
     * @date  2025/08/28 10:53
     */
    BizBxsqLedger detail(BizBxsqLedgerIdParam bizBxsqLedgerIdParam);

    /**
     * 获取报销台账详情
     *
     * @author anran
     * @date  2025/08/28 10:53
     **/
    BizBxsqLedger queryEntity(String id);

}
