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
package vip.xiaonuo.flw.modular.model.provider;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import vip.xiaonuo.flw.api.FlwModelApi;
import vip.xiaonuo.flw.modular.model.param.FlwModelSelectorParam;
import vip.xiaonuo.flw.modular.model.service.FlwModelService;

/**
 * 模型API接口实现类
 *
 * @author xuyuxiang
 * @date 2022/9/2 16:05
 */
@Service
public class FlwModelApiProvider implements FlwModelApi {

    @Resource
    private FlwModelService flwModelService;

    @Override
    public JSONObject queryEntity(String id) {
        return JSONUtil.parseObj(flwModelService.queryEntity(id));
    }

    @Override
    public JSONObject queryEntityByDefinitionId(String processDefinitionId) {
        return JSONUtil.parseObj(flwModelService.queryEntityByDefinitionId(processDefinitionId));
    }

    @SuppressWarnings("ALL")
    @Override
    public Page<JSONObject> modelSelector(String searchKey, String category, String processModelId) {
        FlwModelSelectorParam flwModelSelectorParam = new FlwModelSelectorParam();
        flwModelSelectorParam.setSearchKey(searchKey);
        flwModelSelectorParam.setCategory(category);
        flwModelSelectorParam.setProcessModelId(processModelId);
        return BeanUtil.toBean(flwModelService.modelSelector(flwModelSelectorParam), Page.class);
    }
}
