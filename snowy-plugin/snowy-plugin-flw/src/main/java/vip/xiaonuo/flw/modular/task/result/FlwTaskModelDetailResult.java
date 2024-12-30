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
package vip.xiaonuo.flw.modular.task.result;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * 任务详情结果
 *
 * @author xuyuxiang
 * @date 2022/8/23 15:09
 **/
@Getter
@Setter
public class FlwTaskModelDetailResult {

    /** id */
    @Schema(description = "主键")
    private String id;

    /** 名称 */
    @Schema(description = "名称")
    private String name;

    /** 编码 */
    @Schema(description = "编码")
    private String code;

    /** 版本 */
    @Schema(description = "版本")
    private String versionCode;

    /** 分类 */
    @Schema(description = "分类")
    private String category;

    /** 图标 */
    @Schema(description = "图标")
    private String icon;

    /** 移动端图标 */
    @Schema(description = "移动端图标")
    private String iconMobile;

    /** 颜色 */
    @Schema(description = "颜色")
    private String color;

    /** 数据库表JSON */
    @Schema(description = "数据库表JSON")
    private String tableJson;

    /** 表单JSON */
    @Schema(description = "表单JSON")
    private String formJson;

    /** 表单URL（暂未使用） */
    @Schema(description = "表单URL")
    private String formUrl;

    /** 流程JSON */
    @Schema(description = "流程JSON")
    private String processJson;

    /** 流程XML */
    @Schema(description = "流程XML")
    private String processXml;

    /** 排序码 */
    @Schema(description = "排序码")
    private Integer sortCode;

    /** 模型状态 */
    @Schema(description = "模型状态")
    private String modelStatus;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;
}
