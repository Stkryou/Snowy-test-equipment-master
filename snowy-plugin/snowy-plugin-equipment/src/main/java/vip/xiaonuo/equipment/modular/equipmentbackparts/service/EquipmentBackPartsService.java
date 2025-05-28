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
package vip.xiaonuo.equipment.modular.equipmentbackparts.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.equipment.modular.equipmentbackparts.entity.EquipmentBackParts;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsEditParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsIdParam;
import vip.xiaonuo.equipment.modular.equipmentbackparts.param.EquipmentBackPartsPageParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsin.param.EquipmentBackPartsInAddParam;
import vip.xiaonuo.equipment.modular.equipmentbackpartsout.param.EquipmentBackPartsOutAddParam;

import java.io.IOException;
import java.util.List;

/**
 * 设备-备品备件表Service接口
 *
 * @author zhangp
 * @date  2025/05/27 16:56
 **/
public interface EquipmentBackPartsService extends IService<EquipmentBackParts> {

    /**
     * 获取设备-备品备件表分页
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    Page<EquipmentBackParts> page(EquipmentBackPartsPageParam equipmentBackPartsPageParam);

    /**
     * 添加设备-备品备件表
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    void add(EquipmentBackPartsAddParam equipmentBackPartsAddParam);

    /**
     * 编辑设备-备品备件表
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    void edit(EquipmentBackPartsEditParam equipmentBackPartsEditParam);

    /**
     * 删除设备-备品备件表
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    void delete(List<EquipmentBackPartsIdParam> equipmentBackPartsIdParamList);

    /**
     * 获取设备-备品备件表详情
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     */
    EquipmentBackParts detail(EquipmentBackPartsIdParam equipmentBackPartsIdParam);

    /**
     * 获取设备-备品备件表详情
     *
     * @author zhangp
     * @date  2025/05/27 16:56
     **/
    EquipmentBackParts queryEntity(String id);

    /**
     * 导出台账
     */
    void exportBackParts(EquipmentBackPartsPageParam pageParam, String exportType ,HttpServletResponse response) throws IOException;

    /**
     * 导入
     */
    JSONObject importBackParts(MultipartFile file);

    /**
     * 获取备品备件导入模版
     */
    void downBackPartTemplate(HttpServletResponse response) throws IOException;
    /**
     * 入库
     */
    void backPartsPush(EquipmentBackPartsInAddParam pushParam);

    /**
     * 出库
     */
    void backPartsPop(EquipmentBackPartsOutAddParam popParam);

}
