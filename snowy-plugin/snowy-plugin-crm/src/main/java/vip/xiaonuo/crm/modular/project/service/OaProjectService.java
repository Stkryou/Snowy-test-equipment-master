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
package vip.xiaonuo.crm.modular.project.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.crm.modular.project.entity.OaProject;
import vip.xiaonuo.crm.modular.project.param.OaProjectAddParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectEditParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectIdParam;
import vip.xiaonuo.crm.modular.project.param.OaProjectPageParam;

import java.util.List;

/**
 * 项目信息表Service接口
 *
 * @author yong
 * @date  2025/02/26 09:43
 **/
public interface OaProjectService extends IService<OaProject> {

    /**
     * 获取项目信息表分页
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    Page<OaProject> page(OaProjectPageParam oaProjectPageParam);

    /**
     * 添加项目信息表
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    void add(OaProjectAddParam oaProjectAddParam);

    /**
     * 编辑项目信息表
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    void edit(OaProjectEditParam oaProjectEditParam);

    /**
     * 删除项目信息表
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    void delete(List<OaProjectIdParam> oaProjectIdParamList);

    /**
     * 获取项目信息表详情
     *
     * @author yong
     * @date  2025/02/26 09:43
     */
    OaProject detail(OaProjectIdParam oaProjectIdParam);

    /**
     * 获取项目信息表详情
     *
     * @author yong
     * @date  2025/02/26 09:43
     **/
    OaProject queryEntity(String id);

}
