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
package vip.xiaonuo.mes.modular.processflowdetail.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.mesfile.entity.BizMesFile;
import vip.xiaonuo.mes.modular.processflowdetail.entity.ProcessFlowDetail;
import vip.xiaonuo.mes.modular.processflowdetail.param.*;

import java.util.List;

/**
 * 工艺流程明细表Service接口
 *
 * @author yong
 * @date  2025/02/12 17:08
 **/
public interface ProcessFlowDetailService extends IService<ProcessFlowDetail> {

    /**
     * 获取工艺流程明细表分页
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    Page<ProcessFlowDetail> page(ProcessFlowDetailPageParam processFlowDetailPageParam);

    /**
     * 添加工艺流程明细表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    void add(ProcessFlowDetailAddParam processFlowDetailAddParam);

    /**
     * 编辑工艺流程明细表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    void edit(ProcessFlowDetailEditParam processFlowDetailEditParam);

    /**
     * 删除工艺流程明细表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    void delete(List<ProcessFlowDetailIdParam> processFlowDetailIdParamList);

    /**
     * 获取工艺流程明细表详情
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    ProcessFlowDetail detail(ProcessFlowDetailIdParam processFlowDetailIdParam);

    /**
     * 获取工艺流程明细表详情
     *
     * @author yong
     * @date  2025/02/12 17:08
     **/
    ProcessFlowDetail queryEntity(String id);

    /**
     * 根据工艺流程明细获取ESOP
     *
     * @author yong
     * @date  2025/02/12 17:08
     **/
    List<BizMesFile> getEsopByProcessDetailId(String flowChatId,String processId);

    /**
     * 保存或更新工艺流程明细数据
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    void saveOrUpdate(ProcessFlowDetailSaveOrUpdateParam saveOrUpdateParam);

    /**
     * 获取工艺流程明细表列表
     *
     * @author yong
     * @date  2025/02/12 17:08
     */
    List<ProcessFlowDetail> list(ProcessFlowDetailPageParam processFlowDetailPageParam);
}
