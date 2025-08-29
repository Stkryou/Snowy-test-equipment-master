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
package vip.xiaonuo.biz.modular.oaattendance.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.oaattendance.entity.BizOaAttendance;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceAddParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceEditParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendanceIdParam;
import vip.xiaonuo.biz.modular.oaattendance.param.BizOaAttendancePageParam;
import vip.xiaonuo.biz.modular.oaattendance.vo.BizOaAttendanceVO;

import java.util.List;

/**
 * 考勤主表Service接口
 *
 * @author wsx
 * @date  2025/08/28 10:49
 **/
public interface BizOaAttendanceService extends IService<BizOaAttendance> {

    /**
     * 获取考勤主表分页
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    Page<BizOaAttendanceVO> page(BizOaAttendancePageParam bizOaAttendancePageParam);

    /**
     * 添加考勤主表
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    void add(BizOaAttendanceAddParam bizOaAttendanceAddParam);

    /**
     * 编辑考勤主表
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    void edit(BizOaAttendanceEditParam bizOaAttendanceEditParam);

    /**
     * 删除考勤主表
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    void delete(List<BizOaAttendanceIdParam> bizOaAttendanceIdParamList);

    /**
     * 获取考勤主表详情
     *
     * @author wsx
     * @date  2025/08/28 10:49
     */
    BizOaAttendance detail(BizOaAttendanceIdParam bizOaAttendanceIdParam);

    /**
     * 获取考勤主表详情
     *
     * @author wsx
     * @date  2025/08/28 10:49
     **/
    BizOaAttendance queryEntity(String id);

}
