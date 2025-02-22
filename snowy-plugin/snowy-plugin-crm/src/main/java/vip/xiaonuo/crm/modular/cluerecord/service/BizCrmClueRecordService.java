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
package vip.xiaonuo.crm.modular.cluerecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.cluerecord.entity.BizCrmClueRecord;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordAddParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordEditParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordIdParam;
import vip.xiaonuo.crm.modular.cluerecord.param.BizCrmClueRecordPageParam;

import java.util.List;

/**
 * 线索跟进记录Service接口
 *
 * @author wsx
 * @date  2025/02/22 16:10
 **/
public interface BizCrmClueRecordService extends IService<BizCrmClueRecord> {

    /**
     * 获取线索跟进记录分页
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    Page<BizCrmClueRecord> page(BizCrmClueRecordPageParam bizCrmClueRecordPageParam);

    /**
     * 添加线索跟进记录
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    void add(BizCrmClueRecordAddParam bizCrmClueRecordAddParam);

    /**
     * 编辑线索跟进记录
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    void edit(BizCrmClueRecordEditParam bizCrmClueRecordEditParam);

    /**
     * 删除线索跟进记录
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    void delete(List<BizCrmClueRecordIdParam> bizCrmClueRecordIdParamList);

    /**
     * 获取线索跟进记录详情
     *
     * @author wsx
     * @date  2025/02/22 16:10
     */
    BizCrmClueRecord detail(BizCrmClueRecordIdParam bizCrmClueRecordIdParam);

    /**
     * 获取线索跟进记录详情
     *
     * @author wsx
     * @date  2025/02/22 16:10
     **/
    BizCrmClueRecord queryEntity(String id);

    List<BizCrmClueRecord> getListByClueId(String clueId);

}
