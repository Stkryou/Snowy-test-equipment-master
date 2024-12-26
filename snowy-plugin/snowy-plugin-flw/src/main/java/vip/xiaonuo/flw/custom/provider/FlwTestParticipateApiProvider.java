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
package vip.xiaonuo.flw.custom.provider;

import cn.hutool.core.collection.CollectionUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.api.FlwParticipateApi;

import java.util.List;

/**
 * 参与者API接口实现类，用于可自定义实现节点审批人的获取方式，用于流程设计时选择，作用在配置了该提供者的流程
 *
 * @author xuyuxiang
 * @date 2024/11/4 17:52
 **/
@Slf4j
@Service
public class FlwTestParticipateApiProvider implements FlwParticipateApi {

    /**
     * 获取参与者id集合
     *
     * @author xuyuxiang
     * @date 2024/11/4 18:12
     **/
    @Override
    public List<String> getParticipateUserIdList(String processInstanceId, String taskDefinitionId) {
        // TODO 执行你的方法获取参与者id集合
        log.info(">>> 当前流程实例id是{}，节点id是{}", processInstanceId, taskDefinitionId);
        return CollectionUtil.newArrayList("1", "2", "3");
    }
}
