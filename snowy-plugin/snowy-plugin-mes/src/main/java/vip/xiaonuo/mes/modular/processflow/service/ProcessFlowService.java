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
package vip.xiaonuo.mes.modular.processflow.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.processflow.entity.ProcessFlow;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowAddParam;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowEditParam;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowIdParam;
import vip.xiaonuo.mes.modular.processflow.param.ProcessFlowPageParam;

import java.util.List;

/**
 * 工艺流程表Service接口
 *
 * @author wsx
 * @date  2025/03/05 14:15
 **/
public interface ProcessFlowService extends IService<ProcessFlow> {

    /**
     * 获取工艺流程表分页
     *
     * @author wsx
     * @date  2025/03/05 14:15
     */
    Page<ProcessFlow> page(ProcessFlowPageParam processFlowPageParam);

    /**
     * 添加工艺流程表
     *
     * @author wsx
     * @date  2025/03/05 14:15
     */
    void add(ProcessFlowAddParam processFlowAddParam);

    /**
     * 编辑工艺流程表
     *
     * @author wsx
     * @date  2025/03/05 14:15
     */
    void edit(ProcessFlowEditParam processFlowEditParam);

    /**
     * 删除工艺流程表
     *
     * @author wsx
     * @date  2025/03/05 14:15
     */
    void delete(List<ProcessFlowIdParam> processFlowIdParamList);

    /**
     * 获取工艺流程表详情
     *
     * @author wsx
     * @date  2025/03/05 14:15
     */
    ProcessFlow detail(ProcessFlowIdParam processFlowIdParam);

    /**
     * 获取工艺流程表详情
     *
     * @author wsx
     * @date  2025/03/05 14:15
     **/
    ProcessFlow queryEntity(String id);

    /**
     * 获取工艺流程表列表
     *
     * @author wsx
     * @date  2025/03/05 14:15
     */
    List<ProcessFlow> list(ProcessFlowPageParam processFlowPageParam);

}
