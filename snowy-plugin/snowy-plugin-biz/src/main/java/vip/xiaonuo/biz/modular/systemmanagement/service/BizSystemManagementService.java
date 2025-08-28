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
package vip.xiaonuo.biz.modular.systemmanagement.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.official.param.BizOfficialUpdateParam;
import vip.xiaonuo.biz.modular.official.param.BizOfficialUserParam;
import vip.xiaonuo.biz.modular.systemmanagement.entity.BizSystemManagement;
import vip.xiaonuo.biz.modular.systemmanagement.param.*;

import java.util.List;

/**
 * 制度管理Service接口
 *
 * @author anran
 * @date  2025/08/28 14:54
 **/
public interface BizSystemManagementService extends IService<BizSystemManagement> {

    /**
     * 获取制度管理分页
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    Page<BizSystemManagement> page(BizSystemManagementPageParam bizSystemManagementPageParam);

    /**
     * 添加制度管理
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    void add(BizSystemManagementAddParam bizSystemManagementAddParam);

    /**
     * 编辑制度管理
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    void edit(BizSystemManagementEditParam bizSystemManagementEditParam);

    /**
     * 删除制度管理
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    void delete(List<BizSystemManagementIdParam> bizSystemManagementIdParamList);

    /**
     * 获取制度管理详情
     *
     * @author anran
     * @date  2025/08/28 14:54
     */
    BizSystemManagement detail(BizSystemManagementIdParam bizSystemManagementIdParam);

    /**
     * 获取制度管理详情
     *
     * @author anran
     * @date  2025/08/28 14:54
     **/
    BizSystemManagement queryEntity(String id);

    BizSystemManagementUserParam getUser(String id);

    void changeStatus(BizSystemManagementUpdateParam bizSystemManagementUpdateParam);
}
