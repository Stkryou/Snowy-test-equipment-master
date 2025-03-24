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
package vip.xiaonuo.mes.modular.materialinfo.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.materialinfo.entity.MaterialInfo;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoAddParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoEditParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoIdParam;
import vip.xiaonuo.mes.modular.materialinfo.param.MaterialInfoPageParam;


import java.util.List;

/**
 * 物料信息Service接口
 *
 * @author yong
 * @date  2025/01/02 11:15
 **/
public interface MaterialInfoService extends IService<MaterialInfo> {

    /**
     * 获取物料信息分页
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    Page<MaterialInfo> page(MaterialInfoPageParam materialInfoPageParam);

    /**
     * 添加物料信息
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    void add(MaterialInfoAddParam materialInfoAddParam);

    /**
     * 编辑物料信息
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    void edit(MaterialInfoEditParam materialInfoEditParam);

    /**
     * 删除物料信息
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    void delete(List<MaterialInfoIdParam> materialInfoIdParamList);

    /**
     * 获取物料信息详情
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    MaterialInfo detail(MaterialInfoIdParam materialInfoIdParam);

    /**
     * 获取物料信息详情
     *
     * @author yong
     * @date  2025/01/02 11:15
     **/
    MaterialInfo queryEntity(String id);

    /**
     * 获取物料信息列表
     *
     * @author yong
     * @date  2025/01/02 11:15
     */
    List<MaterialInfo> list(MaterialInfoPageParam materialInfoPageParam);

}
