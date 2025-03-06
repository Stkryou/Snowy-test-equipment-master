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
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.extra.spring.SpringUtil;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.core.ten.FlwTenApi;

/**
 * 工作流租户Api接口提供者
 *
 * @author xuyuxiang
 * @date 2025/1/7 21:00
 **/
@Service
public class FlwTenProvider implements FlwTenApi {

    @Override
    public boolean getTenEnabled() {
        Object tenApiBean = this.getTenApiBean();
        if(ObjectUtil.isNotEmpty(tenApiBean)) {
            return ReflectUtil.invoke(tenApiBean, "getTenEnabled");
        } else {
            return false;
        }
    }

    @Override
    public String getDefaultTenColumnName() {
        Object tenApiBean = this.getTenApiBean();
        if(ObjectUtil.isNotEmpty(tenApiBean)) {
            return ReflectUtil.invoke(tenApiBean, "getDefaultTenColumnName");
        } else {
            return "TENANT_ID";
        }
    }

    @Override
    public String getDefaultTenId() {
        Object tenApiBean = this.getTenApiBean();
        if(ObjectUtil.isNotEmpty(tenApiBean)) {
            return ReflectUtil.invoke(tenApiBean, "getDefaultTenId");
        } else {
            return "-1";
        }
    }

    @Override
    public String getCurrentTenId() {
        Object tenApiBean = this.getTenApiBean();
        if(ObjectUtil.isNotEmpty(tenApiBean)) {
            return ReflectUtil.invoke(tenApiBean, "getCurrentTenId");
        } else {
            return "-1";
        }
    }

    /**
     * 获取TenApi接口的bean
     *
     * @author xuyuxiang
     * @date 2025/1/7 21:06
     **/
    public Object getTenApiBean() {
        try {
            return SpringUtil.getBean("tenApiProvider");
        } catch (Exception ignored) {
            return null;
        }
    }
}
