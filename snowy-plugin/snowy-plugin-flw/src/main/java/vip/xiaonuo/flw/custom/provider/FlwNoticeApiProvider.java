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

import cn.hutool.core.util.ObjectUtil;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.dev.api.DevEmailApi;
import vip.xiaonuo.dev.api.DevMessageApi;
import vip.xiaonuo.dev.api.DevSmsApi;
import vip.xiaonuo.flw.api.FlwNoticeApi;
import vip.xiaonuo.sys.api.SysUserApi;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 流程消息通知API接口实现类，用户可自行定义官方的几个通知渠道的代码
 * 也可扩展其他渠道，如钉钉、WeLink、企业微信等
 * 作用于全部流程
 *
 * @author xuyuxiang
 * @date 2024/11/4 17:44
 **/
@Slf4j
@Service
public class FlwNoticeApiProvider implements FlwNoticeApi {

    @Resource
    private SysUserApi sysUserApi;

    @Resource
    private DevMessageApi devMessageApi;

    @Resource
    private DevEmailApi devEmailApi;

    @Resource
    private DevSmsApi devSmsApi;

    /**
     * 处理消息通知渠道
     *
     * @author xuyuxiang
     * @date 2024/11/4 17:45
     **/
    @Override
    public void handleNoticeChanel(String processNoticeChannel, List<String> userIdList, String noticeContent) {
        switch (processNoticeChannel) {
            case "MSG":
                try {
                    // TODO 执行发送站内信
                    log.info(">>> 给{}发送内容为：{}的站内信", userIdList, noticeContent);
                    devMessageApi.sendMessage(userIdList, noticeContent);
                } catch (Exception e) {
                    log.error(">>> 给{}发送内容为：{}的站内信异常", userIdList, noticeContent);
                    log.error(e.getMessage());
                }
                break;
            case "EMAIL":
                List<String> userEmailList = sysUserApi.getUserListByIdListWithoutException(userIdList).stream()
                        .map(jsonObject -> jsonObject.getStr("email")).collect(Collectors.toList());
                if(ObjectUtil.isNotEmpty(userEmailList)) {
                    try {
                        // TODO 执行发送邮件，使用本地邮件，可改为其他邮件引擎
                        log.info(">>> 给{}发送内容为：{}的EMAIL", userIdList, noticeContent);
                        /*devEmailApi.sendTextEmailLocal(StrUtil.join(StrUtil.COMMA, userEmailList), processNoticeTemplateFormat,
                        processNoticeTemplateFormat, CollectionUtil.newArrayList());*/
                    } catch (Exception e) {
                        log.error(">>> 给{}发送内容为：{}的EMAIL异常", userIdList, noticeContent);
                        log.error(e.getMessage());
                    }
                }
                break;
            case "SMS":
                List<String> userPhoneList = sysUserApi.getUserListByIdListWithoutException(userIdList).stream()
                        .map(jsonObject -> jsonObject.getStr("phone")).collect(Collectors.toList());
                if(ObjectUtil.isNotEmpty(userPhoneList)) {
                    try {
                        // TODO 执行发送短信，默认使用小诺短信，可改为其他短信引擎
                        log.info(">>> 给{}发送内容为：{}的SMS", userIdList, noticeContent);
                        // devSmsApi.sendSmsXiaonuo(StrUtil.join(StrUtil.COMMA, userPhoneList), "签名", "短信内容");
                    } catch (Exception e) {
                        log.error(">>> 给{}发送内容为：{}的SMS异常", userIdList, noticeContent);
                        log.error(e.getMessage());
                    }
                }
                break;
            // TODO 配合前端扩展更多通知渠道
            default:
                throw new CommonException("不支持的通知渠道类型：{}", processNoticeChannel);
        }
    }
}
