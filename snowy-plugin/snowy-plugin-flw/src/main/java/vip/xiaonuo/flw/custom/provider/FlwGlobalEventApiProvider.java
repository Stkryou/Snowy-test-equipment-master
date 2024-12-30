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

import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.engine.delegate.DelegateExecution;
import org.camunda.bpm.engine.delegate.DelegateTask;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.api.FlwGlobalEventApi;

/**
 * 全局事件API接口实现类，用于可自定义在流程开始结束、任务创建、分配、完成时的操作
 * 注意，此部份内容作用于全部流程，如需为某个流程单独配置，请在流程设计时通过执行监听器、节点监听器等方式实现
 * 注意捕获异常，否则会导致流程执行失败
 *
 * @author xuyuxiang
 * @date 2024/11/4 17:52
 **/
@Slf4j
@Service
public class FlwGlobalEventApiProvider implements FlwGlobalEventApi {

    /**
     * 当流程启动时
     *
     * @author xuyuxiang
     * @date 2022/6/15 10:05
     **/
    @Override
    public void onProcessStart(DelegateExecution delegateExecution) {
        // ...
        System.out.println("6666");
    }

    /**
     * 当任务创建时
     *
     * @author xuyuxiang
     * @date 2022/6/15 10:05
     **/
    @Override
    public void onTaskCreate(DelegateTask delegateTask) {
        // ...
    }

    /**
     * 当任务分配时
     *
     * @author xuyuxiang
     * @date 2022/6/15 10:05
     **/
    @Override
    public void onTaskAssignment(DelegateTask delegateTask) {
        // ...
    }

    /**
     * 当任务完成时
     *
     * @author xuyuxiang
     * @date 2022/6/15 10:05
     **/
    @Override
    public void onTaskComplete(DelegateTask delegateTask) {
        // ...
    }

    /**
     * 当流程结束时
     *
     * @author xuyuxiang
     * @date 2022/6/15 10:05
     **/
    @Override
    public void onProcessEnd(DelegateExecution delegateExecution) {
        // ...
    }
}
