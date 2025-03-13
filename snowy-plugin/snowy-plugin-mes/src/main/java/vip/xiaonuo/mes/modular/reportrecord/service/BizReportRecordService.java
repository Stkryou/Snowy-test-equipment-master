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
package vip.xiaonuo.mes.modular.reportrecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.mes.modular.reportrecord.entity.BizReportRecord;
import vip.xiaonuo.mes.modular.reportrecord.param.*;

import java.util.List;
import java.util.Map;

/**
 * 报表记录Service接口
 *
 * @author yong
 * @date  2025/03/12 09:47
 **/
public interface BizReportRecordService extends IService<BizReportRecord> {

    /**
     * 获取报表记录分页
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    Page<BizReportRecord> page(BizReportRecordPageParam bizReportRecordPageParam);

    /**
     * 添加报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    void add(BizReportRecordAddParam bizReportRecordAddParam);

    /**
     * 编辑报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    void edit(BizReportRecordEditParam bizReportRecordEditParam);

    /**
     * 删除报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    void delete(List<BizReportRecordIdParam> bizReportRecordIdParamList);

    /**
     * 获取报表记录详情
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    BizReportRecord detail(BizReportRecordIdParam bizReportRecordIdParam);

    /**
     * 获取报表记录详情
     *
     * @author yong
     * @date  2025/03/12 09:47
     **/
    BizReportRecord queryEntity(String id);

    /**
     * 根据日期获取报表记录详情
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    List<Map<String, Object>> getRecordByDate(BizReportRecordDetailParam bizReportRecordDetailParam);

    /**
     * 添加/更新报表记录
     *
     * @author yong
     * @date  2025/03/12 09:47
     */
    void addOrUpdate(BizReportRecordAddOrUpdateParam bizReportRecordAddOrUpdateParam);

}
