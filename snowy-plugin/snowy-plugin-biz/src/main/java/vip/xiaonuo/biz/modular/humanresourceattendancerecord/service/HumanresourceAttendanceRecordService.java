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
package vip.xiaonuo.biz.modular.humanresourceattendancerecord.service;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.GetMapping;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.entity.HumanresourceAttendanceRecord;
import vip.xiaonuo.biz.modular.humanresourceattendancerecord.param.*;
import vip.xiaonuo.common.pojo.CommonResult;

import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

/**
 * 人事管理-考勤记录表Service接口
 *
 * @author zhangp
 * @date  2025/06/05 08:51
 **/
public interface HumanresourceAttendanceRecordService extends IService<HumanresourceAttendanceRecord> {

    /**
     * 获取人事管理-考勤记录表分页
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    Page<HumanresourceAttendanceRecord> page(HumanresourceAttendanceRecordPageParam humanresourceAttendanceRecordPageParam);

    /**
     * 添加人事管理-考勤记录表
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    void add(HumanresourceAttendanceRecordAddParam humanresourceAttendanceRecordAddParam);

    /**
     * 编辑人事管理-考勤记录表
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    void edit(HumanresourceAttendanceRecordEditParam humanresourceAttendanceRecordEditParam);

    /**
     * 删除人事管理-考勤记录表
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    void delete(List<HumanresourceAttendanceRecordIdParam> humanresourceAttendanceRecordIdParamList);

    /**
     * 获取人事管理-考勤记录表详情
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     */
    HumanresourceAttendanceRecord detail(HumanresourceAttendanceRecordIdParam humanresourceAttendanceRecordIdParam);

    /**
     * 获取人事管理-考勤记录表详情
     *
     * @author zhangp
     * @date  2025/06/05 08:51
     **/
    HumanresourceAttendanceRecord queryEntity(String id);


    /**
     * 获取人事管理-单日考勤数据
     */
    List<JSONObject> getDayData(HumanresourceAttendanceRecordDayParam dayParam);

    /**
     * 获取人事管理-月度考勤数据
     */
    List<JSONObject> getMonthData(HumanresourceAttendanceRecordMonthParam monthParam);

    /**
     * 获取人事管理-迟到数据
     */
    List<JSONObject> getLateData(HumanresourceAttendanceRecordLateParam lateParam);

    /**
     * 获取人事管理-个人数据
     * @return
     */
    List<JSONObject> gePersonData(HumanresourceAttendanceRecordPersonParam personParam);

    JSONObject getEventList(List<HumanresourceAttendanceOriginEventParam> originEventParams);

    /**导出台账**/
    void export(HumanresourceAttendanceRecordPageParam pageParam, String exportType, HttpServletResponse response) throws IOException;

}
