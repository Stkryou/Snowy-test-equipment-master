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
package vip.xiaonuo.qms.modular.meserpinspectionsheet.service;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.entity.BizMesErpInspectionSheet;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetAddParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetEditParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetIdParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.param.BizMesErpInspectionSheetPageParam;
import vip.xiaonuo.qms.modular.meserpinspectionsheet.vo.BizMesErpInspectionSheetDetailVO;

import java.util.List;

/**
 * 待检单_金元纸业Service接口
 *
 * @author wsx
 * @date 2025/07/30 14:25
 **/
public interface BizMesErpInspectionSheetService extends IService<BizMesErpInspectionSheet> {

    /**
     * 获取待检单_金元纸业分页
     *
     * @author wsx
     * @date 2025/07/30 14:25
     */
    Page<BizMesErpInspectionSheet> page(BizMesErpInspectionSheetPageParam bizMesErpInspectionSheetPageParam);

    /**
     * 添加待检单_金元纸业
     *
     * @author wsx
     * @date 2025/07/30 14:25
     */
    void add(BizMesErpInspectionSheetAddParam bizMesErpInspectionSheetAddParam);

    /**
     * 编辑待检单_金元纸业
     *
     * @author wsx
     * @date 2025/07/30 14:25
     */
    void edit(BizMesErpInspectionSheetEditParam bizMesErpInspectionSheetEditParam);

    /**
     * 删除待检单_金元纸业
     *
     * @author wsx
     * @date 2025/07/30 14:25
     */
    void delete(List<BizMesErpInspectionSheetIdParam> bizMesErpInspectionSheetIdParamList);

    /**
     * 获取待检单_金元纸业详情
     *
     * @author wsx
     * @date 2025/07/30 14:25
     */
    BizMesErpInspectionSheetDetailVO detail(BizMesErpInspectionSheetIdParam bizMesErpInspectionSheetIdParam);

    /**
     * 获取待检单_金元纸业详情
     *
     * @author wsx
     * @date 2025/07/30 14:25
     **/
    BizMesErpInspectionSheet queryEntity(String id);

    /**
     * 获取ERP待检单详情
     *
     * @author wsx
     * @date 2025/07/30 14:25
     **/
    JSONObject getErpInspectionSheetDetail(String id);

}
