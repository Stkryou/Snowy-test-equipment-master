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
package vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import vip.xiaonuo.common.pojo.CommonEntity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 工作流-人力资源-入职申请表实体
 *
 * @author zhangp
 * @date  2025/06/24 11:27
 **/
@Getter
@Setter
@TableName("BIZ_FLOW_RLZY_RZSQB")
public class BizFlowRlzyRzsqb extends CommonEntity {

    /** 家庭成员单位3 */
    @Schema(description = "家庭成员单位3")
    private String jtcydw3;

    /** 家庭成员单位2 */
    @Schema(description = "家庭成员单位2")
    private String jtcydw2;

    /** 家庭成员单位1 */
    @Schema(description = "家庭成员单位1")
    private String jtcydw1;

    /** 离职原因3 */
    @Schema(description = "离职原因3")
    private String yy3;

    /** 离职原因2 */
    @Schema(description = "离职原因2")
    private String yy2;

    /** 离职原因1 */
    @Schema(description = "离职原因1")
    private String yy1;

    /** 工作单位3 */
    @Schema(description = "工作单位3")
    private String dw3;

    /** 工作单位2 */
    @Schema(description = "工作单位2")
    private String dw2;

    /** 工作单位1 */
    @Schema(description = "工作单位1")
    private String dw1;

    /** 职务3 */
    @Schema(description = "职务3")
    private String zw3;

    /** 职务2 */
    @Schema(description = "职务2")
    private String zw2;

    /** 职务1 */
    @Schema(description = "职务1")
    private String zw1;

    /** 工作时间3 */
    @Schema(description = "工作时间3")
    private String sj3;

    /** 工作时间2 */
    @Schema(description = "工作时间2")
    private String sj2;

    /** 工作时间1 */
    @Schema(description = "工作时间1")
    private String sj1;

    /** 电话3 */
    @Schema(description = "电话3")
    private String dh3;

    /** 电话2 */
    @Schema(description = "电话2")
    private String dh2;

    /** 电话1 */
    @Schema(description = "电话1")
    private String dh1;

    /** 关系3 */
    @Schema(description = "关系3")
    private String gx3;

    /** 关系2 */
    @Schema(description = "关系2")
    private String gx2;

    /** 关系1 */
    @Schema(description = "关系1")
    private String gx1;

    /** 联系人3 */
    @Schema(description = "联系人3")
    private String lxr3;

    /** 联系人2 */
    @Schema(description = "联系人2")
    private String lxr2;

    /** 联系人1 */
    @Schema(description = "联系人1")
    private String lxr1;

    /** 体检报告 */
    @Schema(description = "体检报告")
    private String tjbg;

    /** 身份证反面 */
    @Schema(description = "身份证反面")
    private String sfzf;

    /** 身份证正面 */
    @Schema(description = "身份证正面")
    private String sfzz;

    /** 特种作业操作证 */
    @Schema(description = "特种作业操作证")
    private String czz;

    /** 入职时间 */
    @Schema(description = "入职时间")
    private Date rztime;

    /** 工种 */
    @Schema(description = "工种")
    private String gz;

    /** 入职部门 */
    @Schema(description = "入职部门")
    private String bm;

    /** 毕业院校 */
    @Schema(description = "毕业院校")
    private String school;

    /** 体重 */
    @Schema(description = "体重")
    private String tz;

    /** 身高 */
    @Schema(description = "身高")
    private String sg;

    /** 身体状态 */
    @Schema(description = "身体状态")
    private String stzt;

    /** 现居住地 */
    @Schema(description = "现居住地")
    private String nowdz;

    /** 联系电话 */
    @Schema(description = "联系电话")
    private String lxdh;

    /** 户籍地址 */
    @Schema(description = "户籍地址")
    private String hjdizhi;

    /** 身份证号 */
    @Schema(description = "身份证号")
    private String idcard;

    /** 学历 */
    @Schema(description = "学历")
    private String xn;

    /** 政治面貌 */
    @Schema(description = "政治面貌")
    private String zzmm;

    /** 婚姻状态 */
    @Schema(description = "婚姻状态")
    private String hyzt;

    /** 出生日期 */
    @Schema(description = "出生日期")
    private Date csrq;

    /** 民族 */
    @Schema(description = "民族")
    private String mz;

    /** 年龄 */
    @Schema(description = "年龄")
    private String nl;

    /** 性别 */
    @Schema(description = "性别")
    private String xb;

    /** 姓名 */
    @Schema(description = "姓名")
    private String xm;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /** 租户id */
    @Schema(description = "租户id")
    private String tenantId;

    /** 扩展信息 */
    @Schema(description = "扩展信息")
    private String extJson;

    /** 删除标志 */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /** 创建时间 */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /** 创建用户 */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /** 更新时间 */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /** 更新用户 */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;

    @Schema(description = "部门名称")
    @TableField(exist = false)
    private String departMent;
}
