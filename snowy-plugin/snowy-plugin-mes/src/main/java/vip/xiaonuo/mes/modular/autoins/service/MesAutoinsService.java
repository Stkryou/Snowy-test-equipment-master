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
package vip.xiaonuo.mes.modular.autoins.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.autoins.entity.BizAutoins;
import vip.xiaonuo.mes.modular.autoins.param.BizAutoinsAddParam;
import vip.xiaonuo.mes.modular.autoins.param.BizAutoinsEditParam;
import vip.xiaonuo.mes.modular.autoins.param.BizAutoinsIdParam;
import vip.xiaonuo.mes.modular.autoins.param.BizAutoinsPageParam;


import java.util.List;

/**
 * 流水号表Service接口
 *
 * @author wsx
 * @date  2024/12/30 14:55
 **/
public interface MesAutoinsService extends IService<BizAutoins> {

    /**
     * 获取流水号表分页
     *
     * @author wsx
     * @date  2024/12/30 14:55
     */
    Page<BizAutoins> page(BizAutoinsPageParam equipmentAutoinsPageParam);

    /**
     * 添加流水号表
     *
     * @author wsx
     * @date  2024/12/30 14:55
     */
    void add(BizAutoinsAddParam equipmentAutoinsAddParam);

    /**
     * 编辑流水号表
     *
     * @author wsx
     * @date  2024/12/30 14:55
     */
    void edit(BizAutoinsEditParam equipmentAutoinsEditParam);

    /**
     * 删除流水号表
     *
     * @author wsx
     * @date  2024/12/30 14:55
     */
    void delete(List<BizAutoinsIdParam> equipmentAutoinsIdParamList);

    /**
     * 获取流水号表详情
     *
     * @author wsx
     * @date  2024/12/30 14:55
     */
    BizAutoins detail(BizAutoinsIdParam equipmentAutoinsIdParam);

    /**
     * 获取流水号表详情
     *
     * @author wsx
     * @date  2024/12/30 14:55
     **/
    BizAutoins queryEntity(String id);

    /**
     * 获取新的流水号
     */
    String getAutoIns(String insName);

    /**
     * 获取新的流水号
     */
    String getAutoIns(String insName,Boolean needDate);
}
