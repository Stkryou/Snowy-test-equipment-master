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
package vip.xiaonuo.qms.modular.meserpinspectionsheet.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 待检单_金元纸业实体
 *
 * @author wsx
 * @date 2025/07/30 14:25
 **/
@Getter
@Setter
@TableName("biz_mes_erp_inspection_sheet")
public class BizMesErpInspectionSheet {

    /**
     * 产品名称
     */
    @Schema(description = "产品名称")
    private String erpinfoProjectName;

    /**
     * 生产时间
     */
    @Schema(description = "生产时间")
    private Date erpinfoProductionTime;

    /**
     * 送检单号
     */
    @Schema(description = "送检单号")
    private String erpinfoSubmissionNumber;

    /**
     * 产品规格
     */
    @Schema(description = "产品规格")
    private String erpinfoProductionSpecifications;

    /**
     * 单据编号
     */
    @Schema(description = "单据编号")
    private String erpinfoReceiptNumber;

    /**
     * 送检时间
     */
    @Schema(description = "送检时间")
    private Date erpinfoSubmissionTime;

    /**
     * 检测仪器
     */
    @Schema(description = "检测仪器")
    private String testinfoDetectingInstrument;

    /**
     * 检验人员
     */
    @Schema(description = "检验人员")
    private String testinfoInspectionPersonnel;

    /**
     * 检测结果
     */
    @Schema(description = "检测结果")
    private Boolean testinfoTestingResult;

    /**
     * 定量值
     */
    @Schema(description = "定量值")
    private BigDecimal testinfoTvalueQuantify;

    /**
     * 白度值
     */
    @Schema(description = "白度值")
    private BigDecimal testinfoTvalueWhitness;

    /**
     * 厚度值
     */
    @Schema(description = "厚度值")
    private BigDecimal testinfoTvalueThickness;

    /**
     * 柔软度值
     */
    @Schema(description = "柔软度值")
    private BigDecimal testinfoTvalueScratchability;

    /**
     * 伸长率值
     */
    @Schema(description = "伸长率值")
    private BigDecimal testinfoTvalueElongation;

    /**
     * 纵向湿抗值
     */
    @Schema(description = "纵向湿抗值")
    private BigDecimal testinfoTvalueLongitudinalWatResistance;

    /**
     * 横向湿抗值
     */
    @Schema(description = "横向湿抗值")
    private BigDecimal testinfoTvalueTransverseWatResistance;

    /**
     * 纵向抗张指数值
     */
    @Schema(description = "纵向抗张指数值")
    private BigDecimal testinfoTvalueLongitudinalTensileIndex;

    /**
     * 横向抗张指数值
     */
    @Schema(description = "横向抗张指数值")
    private BigDecimal testinfoTvalueTransverseTensileIndex;

    /**
     * 高位箱叩解度
     */
    @Schema(description = "高位箱叩解度")
    private String testinfoTvalueGwxkjd;

    /**
     * 浆网速比
     */
    @Schema(description = "浆网速比")
    private String testinfoTvalueJwsb;

    /**
     * 分切规格
     */
    @Schema(description = "分切规格")
    private String testinfoTvalueFqgg;

    /**
     * 盘纸重量
     */
    @Schema(description = "盘纸重量")
    private String testinfoTvaluePzzl;

    /**
     * 配比
     */
    @Schema(description = "配比")
    private String testinfoTvalueMatching;

    /**
     * 定量结论
     */
    @Schema(description = "定量结论")
    private String testinfoTresultQuantify;

    /**
     * 白度结论
     */
    @Schema(description = "白度结论")
    private String testinfoTresultWhitness;

    /**
     * 厚度结论
     */
    @Schema(description = "厚度结论")
    private String testinfoTresultThickness;

    /**
     * 柔软度结论
     */
    @Schema(description = "柔软度结论")
    private String testinfoTresultScratchability;

    /**
     * 伸长率结论
     */
    @Schema(description = "伸长率结论")
    private String testinfoTresultElongation;

    /**
     * 纵向湿抗结论
     */
    @Schema(description = "纵向湿抗结论")
    private String testinfoTresultLongitudinalWatResistance;

    /**
     * 横向湿抗结论
     */
    @Schema(description = "横向湿抗结论")
    private String testinfoTresultTransverseWatResistance;

    /**
     * 纵向抗张指数结论
     */
    @Schema(description = "纵向抗张指数结论")
    private String testinfoTresultLongitudinalTensileIndex;

    /**
     * 横向抗张指数结论
     */
    @Schema(description = "横向抗张指数结论")
    private String testinfoTresultTransverseTensileIndex;

    /**
     * 定量测试时间
     */
    @Schema(description = "定量测试时间")
    private Date testinfoTtimeQuantify;

    /**
     * 白度测试时间
     */
    @Schema(description = "白度测试时间")
    private Date testinfoTtimeWhitness;

    /**
     * 厚度测试时间
     */
    @Schema(description = "厚度测试时间")
    private Date testinfoTtimeThickness;

    /**
     * 柔软度测试时间
     */
    @Schema(description = "柔软度测试时间")
    private Date testinfoTtimeScratchability;

    /**
     * 伸长率测试时间
     */
    @Schema(description = "伸长率测试时间")
    private Date testinfoTtimeElongation;

    /**
     * 纵向湿抗测试时间
     */
    @Schema(description = "纵向湿抗测试时间")
    private Date testinfoTtimeLongitudinalWatResistance;

    /**
     * 横向湿抗测试时间
     */
    @Schema(description = "横向湿抗测试时间")
    private Date testinfoTtimeTransverseWatResistance;

    /**
     * 纵向抗张指数测试时间
     */
    @Schema(description = "纵向抗张指数测试时间")
    private Date testinfoTtimeLongitudinalTensileIndex;

    /**
     * 横向抗张指数测试时间
     */
    @Schema(description = "横向抗张指数测试时间")
    private Date testinfoTtimeTransverseTensileIndex;

    /**
     * 分切规格测试时间
     */
    @Schema(description = "分切规格测试时间")
    private Date testinfoTtimeFqgg;

    /**
     * 定量测试设备
     */
    @Schema(description = "定量测试设备")
    private String testinfoTequipmentQuantify;

    /**
     * 白度测试设备
     */
    @Schema(description = "白度测试设备")
    private String testinfoTequipmentWhitness;

    /**
     * 厚度测试设备
     */
    @Schema(description = "厚度测试设备")
    private String testinfoTequipmentThickness;

    /**
     * 柔软度测试设备
     */
    @Schema(description = "柔软度测试设备")
    private String testinfoTequipmentScratchability;

    /**
     * 伸长率测试设备
     */
    @Schema(description = "伸长率测试设备")
    private String testinfoTequipmentElongation;

    /**
     * 纵向湿抗测试设备
     */
    @Schema(description = "纵向湿抗测试设备")
    private String testinfoTequipmentLongitudinalWatResistance;

    /**
     * 横向湿抗测试设备
     */
    @Schema(description = "横向湿抗测试设备")
    private String testinfoTequipmentTransverseWatResistance;

    /**
     * 纵向抗张指数测试设备
     */
    @Schema(description = "纵向抗张指数测试设备")
    private String testinfoTequipmentLongitudinalTensileIndex;

    /**
     * 横向抗张指数测试设备
     */
    @Schema(description = "横向抗张指数测试设备")
    private String testinfoTequipmentTransverseTensileIndex;

    /**
     * 分切规格测试设备
     */
    @Schema(description = "分切规格测试设备")
    private String testinfoTequipmentFqgg;

//    /** 合格数 */
//    @Schema(description = "合格数")
//    private Integer testinfoQualifiedsnum;

    /**
     * 主键
     */
    /** 审核状态 */
    @Schema(description = "审核状态")
    private String auditStatus;

    /** 主键 */
    @TableId
    @Schema(description = "主键")
    private String id;

    /**
     * 租户id
     */
    @Schema(description = "租户id")
    private String tenantId;

    /**
     * 扩展信息
     */
    @Schema(description = "扩展信息")
    private String extJson;

    /**
     * 删除标志
     */
    @Schema(description = "删除标志")
    @TableLogic
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    /**
     * 创建用户
     */
    @Schema(description = "创建用户")
    @TableField(fill = FieldFill.INSERT)
    private String createUser;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.UPDATE)
    private Date updateTime;

    /**
     * 更新用户
     */
    @Schema(description = "更新用户")
    @TableField(fill = FieldFill.UPDATE)
    private String updateUser;

    @Schema(description = "送检数量")
    private BigDecimal submissionNum;


    @Schema(description = "合格数量")
    private BigDecimal qualifiedNum;

    @Schema(description = "不合格数量")
    private BigDecimal unQualifiedNum;

    @Schema(description = "项目指标模板")
    private String templateName;

}
