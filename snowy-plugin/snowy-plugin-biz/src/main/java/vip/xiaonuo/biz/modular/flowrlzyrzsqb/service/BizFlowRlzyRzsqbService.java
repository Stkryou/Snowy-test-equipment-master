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
package vip.xiaonuo.biz.modular.flowrlzyrzsqb.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity.BizFlowRlzyRzsqb;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.*;

import java.io.IOException;
import java.util.List;

/**
 * 工作流-人力资源-入职申请表Service接口
 *
 * @author zhangp
 * @date  2025/06/24 11:27
 **/
public interface BizFlowRlzyRzsqbService extends IService<BizFlowRlzyRzsqb> {

    /**
     * 获取工作流-人力资源-入职申请表分页
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    Page<BizFlowRlzyRzsqb> page(BizFlowRlzyRzsqbPageParam bizFlowRlzyRzsqbPageParam);

    /**
     * 添加工作流-人力资源-入职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    void add(BizFlowRlzyRzsqbAddParam bizFlowRlzyRzsqbAddParam);

    /**
     * 编辑工作流-人力资源-入职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    void edit(BizFlowRlzyRzsqbEditParam bizFlowRlzyRzsqbEditParam);

    /**
     * 删除工作流-人力资源-入职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    void delete(List<BizFlowRlzyRzsqbIdParam> bizFlowRlzyRzsqbIdParamList);

    /**
     * 获取工作流-人力资源-入职申请表详情
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     */
    BizFlowRlzyRzsqb detail(BizFlowRlzyRzsqbIdParam bizFlowRlzyRzsqbIdParam);

    /**
     * 获取工作流-人力资源-入职申请表详情
     *
     * @author zhangp
     * @date  2025/06/24 11:27
     **/
    BizFlowRlzyRzsqb queryEntity(String id);

    /**
     * 获取工作流-人力资源-入职申请表导出
     *
     * @author gouyu
     * @date  2025/08/13 11:27
     **/
    void exportRlzyRzsqb(BizFlowRlzyRzsqbExportParam bizFlowRlzyRzsqbExportParam, HttpServletResponse response) throws IOException;
}
