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
package vip.xiaonuo.biz.modular.meetingroom.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.meetingroom.entity.BizMeetingRoom;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomAddParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomEditParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomIdParam;
import vip.xiaonuo.biz.modular.meetingroom.param.BizMeetingRoomPageParam;
import vip.xiaonuo.biz.modular.meetingroom.vo.BizMeetingRoomVO;

import java.util.List;
import java.util.Map;

/**
 * 会议室管理Service接口
 *
 * @author wsx
 * @date  2025/02/14 14:32
 **/
public interface BizMeetingRoomService extends IService<BizMeetingRoom> {

    /**
     * 获取会议室管理分页
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    Page<BizMeetingRoom> page(BizMeetingRoomPageParam bizMeetingRoomPageParam);

    /**
     * 添加会议室管理
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    void add(BizMeetingRoomAddParam bizMeetingRoomAddParam);

    /**
     * 编辑会议室管理
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    void edit(BizMeetingRoomEditParam bizMeetingRoomEditParam);

    /**
     * 删除会议室管理
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    void delete(List<BizMeetingRoomIdParam> bizMeetingRoomIdParamList);

    /**
     * 获取会议室管理详情
     *
     * @author wsx
     * @date  2025/02/14 14:32
     */
    BizMeetingRoom detail(BizMeetingRoomIdParam bizMeetingRoomIdParam);

    /**
     * 获取会议室管理详情
     *
     * @author wsx
     * @date  2025/02/14 14:32
     **/
    BizMeetingRoom queryEntity(String id);

    List<Map<String,Object>> queryRoomList(BizMeetingRoomPageParam bizMeetingRoomPageParam);
}
