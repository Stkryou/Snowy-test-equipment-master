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
package vip.xiaonuo.wms.modular.smaterial.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.wms.modular.smaterial.entity.WmsMaterial;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialAddParam;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialEditParam;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialIdParam;
import vip.xiaonuo.wms.modular.smaterial.param.WmsMaterialPageParam;

import java.util.List;

/**
 * 物料档案Service接口
 *
 * @author qf
 * @date  2025/02/21 16:23
 **/
public interface WmsMaterialService extends IService<WmsMaterial> {

    /**
     * 获取物料档案分页
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    Page<WmsMaterial> page(WmsMaterialPageParam wmsMaterialPageParam);

    /**
     * 添加物料档案
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    void add(WmsMaterialAddParam wmsMaterialAddParam);

    /**
     * 编辑物料档案
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    void edit(WmsMaterialEditParam wmsMaterialEditParam);

    /**
     * 删除物料档案
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    void delete(List<WmsMaterialIdParam> wmsMaterialIdParamList);

    /**
     * 获取物料档案详情
     *
     * @author qf
     * @date  2025/02/21 16:23
     */
    WmsMaterial detail(WmsMaterialIdParam wmsMaterialIdParam);

    /**
     * 获取物料档案详情
     *
     * @author qf
     * @date  2025/02/21 16:23
     **/
    WmsMaterial queryEntity(String id);

}
