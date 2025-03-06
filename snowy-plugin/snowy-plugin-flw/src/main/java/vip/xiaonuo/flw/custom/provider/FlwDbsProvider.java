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
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.core.dbs.FlwDbsApi;

import javax.sql.DataSource;

/**
 * 工作流数据源Api接口实现类
 *
 * @author xuyuxiang
 * @date 2025/1/7 21:04
 **/
@Service
public class FlwDbsProvider implements FlwDbsApi {

    @Resource
    private DataSource dataSource;

    @Override
    public DataSource getCurrentDataSource() {
        Object dbsApiBean = this.getDbsApiBean();
        if(ObjectUtil.isNotEmpty(dbsApiBean)) {
            return ReflectUtil.invoke(dbsApiBean, "getCurrentDataSource");
        } else {
            return dataSource;
        }
    }

    /**
     * 获取DbsApi接口的bean
     *
     * @author xuyuxiang
     * @date 2025/1/7 21:06
     **/
    public Object getDbsApiBean() {
        try {
            return SpringUtil.getBean("dbsApiProvider");
        } catch (Exception ignored) {
            return null;
        }
    }
}
