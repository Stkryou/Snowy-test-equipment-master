/*
Copyright [2020] [https://www.xiaonuo.vip]

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

  http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.

Snowy采用APACHE LICENSE 2.0开源协议，您在使用过程中，需要注意以下几点：

1.请不要删除和修改根目录下的LICENSE文件。
2.请不要删除和修改Snowy源码头部的版权声明。
3.请保留源码和相关描述文件的项目出处，作者声明等。
4.分发源码时候，请注明软件出处 https://gitee.com/xiaonuobase/snowy
5.在修改包名，模块名称，项目代码等时，请注明软件出处 https://gitee.com/xiaonuobase/snowy
6.若您的项目无法满足以上几点，可申请商业授权，获取Snowy商业授权许可，请在官网购买授权，地址为 https://www.xiaonuo.vip
 */
package vip.xiaonuo.biz.modular.jzprocess.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import vip.xiaonuo.common.pojo.CommonEntity;

/**
 * 工序表
 *
 * @author y.j
 * @date 2023-04-18 11:58:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("jz_process")
public class JzProcess extends CommonEntity {

    /**
     * 主键id
     */
    @TableId(type = IdType.ASSIGN_ID)
    @Schema(description ="主键id")
    private Long id;

    /**
     * 工序名称
     */
    @Excel(name = "工序名称")
    @Schema(description ="工序名称")
    private String processName;

    /**
     * 工序编码
     */
    @Excel(name = "工序编码")
    @Schema(description ="工序编码")
    private String processCode;

    /**
     * 加工时间(h)
     */
    @Excel(name = "加工时间(h)")
    @Schema(description ="加工时间(h)")
    private Double processTime;

    /**
     * 工序描述
     */
    @Excel(name = "工序描述")
    @Schema(description ="工序描述")
    private String processDesc;

    /**
     * 备注
     */
    @Excel(name = "备注")
    @Schema(description ="备注")
    private String comment;


    /**
     * 点位
     */
    @Excel(name = "点位")
    @Schema(description ="点位")
    private String wcsLocation;

}
