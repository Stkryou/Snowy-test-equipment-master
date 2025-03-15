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
package vip.xiaonuo.equipment.modular.equipmentcategory.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.equipment.modular.equipmentcategory.entity.BizEquipmentCategory;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryAddParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryEditParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryIdParam;
import vip.xiaonuo.equipment.modular.equipmentcategory.param.BizEquipmentCategoryPageParam;

import java.io.IOException;
import java.util.List;

/**
 * 设备分类Service接口
 *
 * @author wsx
 * @date  2024/12/27 14:13
 **/
public interface BizEquipmentCategoryService extends IService<BizEquipmentCategory> {

    /**
     * 获取设备分类分页
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    Page<BizEquipmentCategory> page(BizEquipmentCategoryPageParam equipmentEquipmentCategoryPageParam);

    /**
     * 添加设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    void add(BizEquipmentCategoryAddParam equipmentEquipmentCategoryAddParam);

    /**
     * 编辑设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    void edit(BizEquipmentCategoryEditParam equipmentEquipmentCategoryEditParam);

    /**
     * 删除设备分类
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    void delete(List<BizEquipmentCategoryIdParam> equipmentEquipmentCategoryIdParamList);

    /**
     * 获取设备分类详情
     *
     * @author wsx
     * @date  2024/12/27 14:13
     */
    BizEquipmentCategory detail(BizEquipmentCategoryIdParam equipmentEquipmentCategoryIdParam);

    /**
     * 获取设备分类详情
     *
     * @author wsx
     * @date  2024/12/27 14:13
     **/
    BizEquipmentCategory queryEntity(String id);

    /**
     * 下载设备台账模版
     *
     * @author gouyu
     * @date  2025/03/14 14:13
     **/
    void downloadImportEquipmentTemplate(HttpServletResponse response) throws IOException;

    /**
     * 设备台账模版导入
     *
     * @author gouyu
     * @date  2025/03/14 14:13
     **/
    JSONObject importEquipment(MultipartFile file);
}
