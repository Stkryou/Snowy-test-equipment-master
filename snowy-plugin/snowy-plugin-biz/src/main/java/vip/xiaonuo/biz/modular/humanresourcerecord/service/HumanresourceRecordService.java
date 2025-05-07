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
package vip.xiaonuo.biz.modular.humanresourcerecord.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.humanresourcerecord.entity.HumanresourceRecord;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordAddParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordEditParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordIdParam;
import vip.xiaonuo.biz.modular.humanresourcerecord.param.HumanresourceRecordPageParam;

import java.util.List;

/**
 * 人事管理_人事档案Service接口
 *
 * @author zhangp
 * @date  2025/05/06 14:25
 **/
public interface HumanresourceRecordService extends IService<HumanresourceRecord> {

    /**
     * 获取人事管理_人事档案分页
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    Page<HumanresourceRecord> page(HumanresourceRecordPageParam humanresourceRecordPageParam);

    /**
     * 添加人事管理_人事档案
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    void add(HumanresourceRecordAddParam humanresourceRecordAddParam);

    /**
     * 编辑人事管理_人事档案
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    void edit(HumanresourceRecordEditParam humanresourceRecordEditParam);

    /**
     * 删除人事管理_人事档案
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    void delete(List<HumanresourceRecordIdParam> humanresourceRecordIdParamList);

    /**
     * 获取人事管理_人事档案详情
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     */
    HumanresourceRecord detail(HumanresourceRecordIdParam humanresourceRecordIdParam);

    /**
     * 获取人事管理_人事档案详情
     *
     * @author zhangp
     * @date  2025/05/06 14:25
     **/
    HumanresourceRecord queryEntity(String id);

}
