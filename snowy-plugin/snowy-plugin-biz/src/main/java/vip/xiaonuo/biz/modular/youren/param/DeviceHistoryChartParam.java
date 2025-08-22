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
package vip.xiaonuo.biz.modular.youren.param;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 设备历史数据图表查询参数
 *
 * @author xuyuxiang
 * @date 2024/1/1 00:00
 **/
@Data
public class DeviceHistoryChartParam {

    /**
     * 设备1编号
     */
    @NotBlank(message = "设备1编号不能为空")
    private String device1Id;

    /**
     * 设备1点编号
     */
    @NotNull(message = "设备1点编号不能为空")
    private Long dataPoint1Id;

    /**
     * 设备1名称
     */
    @NotBlank(message = "设备1名称不能为空")
    private String device1Name;

    /**
     * 设备2编号
     */
    @NotBlank(message = "设备2编号不能为空")
    private String device2Id;

    /**
     * 设备2点编号
     */
    @NotNull(message = "设备2点编号不能为空")
    private Long dataPoint2Id;

    /**
     * 设备2名称
     */
    @NotBlank(message = "设备2名称不能为空")
    private String device2Name;
}