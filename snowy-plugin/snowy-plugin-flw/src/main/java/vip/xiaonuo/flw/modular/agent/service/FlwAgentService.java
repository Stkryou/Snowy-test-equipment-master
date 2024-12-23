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
package vip.xiaonuo.flw.modular.agent.service;

import cn.hutool.core.lang.tree.Tree;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.flw.modular.agent.entity.FlwAgent;
import vip.xiaonuo.flw.modular.agent.param.*;
import vip.xiaonuo.flw.modular.agent.result.FlwAgentUserResult;
import vip.xiaonuo.flw.modular.model.entity.FlwModel;

import java.util.List;

/**
 * 流程委托Service接口
 *
 * @author yubaoshan
 * @date  2024/07/26 22:26
 **/
public interface FlwAgentService extends IService<FlwAgent> {

    /**
     * 获取流程委托分页
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    Page<FlwAgent> page(FlwAgentPageParam flwAgentPageParam);

    /**
     * 获取委托给自己的分页
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    Page<FlwAgent> agentPage(FlwAgentPageParam flwAgentPageParam);

    /**
     * 添加流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    void add(FlwAgentAddParam flwAgentAddParam);

    /**
     * 编辑流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    void edit(FlwAgentEditParam flwAgentEditParam);

    /**
     * 结束流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    void endAgent(FlwAgentIdParam flwAgentIdParam);

    /**
     * 删除流程委托
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    void delete(List<FlwAgentIdParam> flwAgentIdParamList);

    /**
     * 获取流程委托详情
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    FlwAgent detail(FlwAgentIdParam flwAgentIdParam);

    /**
     * 获取流程委托详情
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     **/
    FlwAgent queryEntity(String id);

    /**
     * 获取组织树
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    List<Tree<String>> orgTree();

    /**
     * 获取用户选择器
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    Page<FlwAgentUserResult> userSelector(FlwAgentUserSelectorParam flwAgentUserSelectorParam);

    /**
     * 获取用户流程选择器
     *
     * @author yubaoshan
     * @date  2024/07/26 22:26
     */
    Page<FlwModel> userModelSelector(FlwAgentModelSelectorParam flwAgentModelSelectorParam);

    /**
     * 根据委托人的指定流程和当前日期获取受托人
     *
     * @author xuyuxiang
     * @date 2024/7/31 9:31
     **/
    String getAgentUserByPrincipalUserWithProcessAndCurrentDate(String principalUser, String processDefinitionId);
}
