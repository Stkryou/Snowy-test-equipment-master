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
package vip.xiaonuo.equipment.modular.equipmentbasicinfo.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.entity.BizEquipmentBasicInfo;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoAddParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoEditParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoIdParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.param.BizEquipmentBasicInfoPageParam;
import vip.xiaonuo.equipment.modular.equipmentbasicinfo.vo.EquipmentBasicInfoVO;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

/**
 * 设备信息Service接口
 *
 * @author wsx
 * @date  2024/12/27 14:12
 **/
public interface BizEquipmentBasicInfoService extends IService<BizEquipmentBasicInfo> {

    /**
     * 获取设备信息分页
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    Page<BizEquipmentBasicInfo> page(BizEquipmentBasicInfoPageParam equipmentEquipmentBasicInfoPageParam);

    /**
     * 添加设备信息
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    void add(BizEquipmentBasicInfoAddParam equipmentEquipmentBasicInfoAddParam);

    /**
     * 编辑设备信息
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    void edit(BizEquipmentBasicInfoEditParam equipmentEquipmentBasicInfoEditParam);

    /**
     * 删除设备信息
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    void delete(List<BizEquipmentBasicInfoIdParam> equipmentEquipmentBasicInfoIdParamList);

    /**
     * 获取设备信息详情
     *
     * @author wsx
     * @date  2024/12/27 14:12
     */
    BizEquipmentBasicInfo detail(BizEquipmentBasicInfoIdParam equipmentEquipmentBasicInfoIdParam);

    /**
     * 获取设备信息详情
     *
     * @author wsx
     * @date  2024/12/27 14:12
     **/
    BizEquipmentBasicInfo queryEntity(String id);

    List<BizEquipmentBasicInfo> getEquipmentBasicInfoVOList(List<String> ids);


    /**
     * 获取设备ID名称MAP
     */
    HashMap<String, String> getEquipmentIdNameMap();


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


    BizEquipmentBasicInfo getEquipmentByBillCode(String billCode, String doMain);

    void pushEquipmentData(BizEquipmentBasicInfo equipmentBasicInfo);

}
