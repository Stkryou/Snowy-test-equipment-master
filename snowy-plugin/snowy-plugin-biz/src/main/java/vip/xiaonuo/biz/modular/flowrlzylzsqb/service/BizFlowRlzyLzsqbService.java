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
package vip.xiaonuo.biz.modular.flowrlzylzsqb.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.entity.BizFlowRlzyLzsqb;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.*;

import java.io.IOException;
import java.util.List;

/**
 * 工作流-人力资源-离职申请表Service接口
 *
 * @author zhangp
 * @date  2025/06/24 11:30
 **/
public interface BizFlowRlzyLzsqbService extends IService<BizFlowRlzyLzsqb> {

    /**
     * 获取工作流-人力资源-离职申请表分页
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    Page<BizFlowRlzyLzsqb> page(BizFlowRlzyLzsqbPageParam bizFlowRlzyLzsqbPageParam);

    /**
     * 添加工作流-人力资源-离职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    void add(BizFlowRlzyLzsqbAddParam bizFlowRlzyLzsqbAddParam);

    /**
     * 编辑工作流-人力资源-离职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    void edit(BizFlowRlzyLzsqbEditParam bizFlowRlzyLzsqbEditParam);

    /**
     * 删除工作流-人力资源-离职申请表
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    void delete(List<BizFlowRlzyLzsqbIdParam> bizFlowRlzyLzsqbIdParamList);

    /**
     * 获取工作流-人力资源-离职申请表详情
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     */
    BizFlowRlzyLzsqb detail(BizFlowRlzyLzsqbIdParam bizFlowRlzyLzsqbIdParam);

    /**
     * 获取工作流-人力资源-离职申请表详情
     *
     * @author zhangp
     * @date  2025/06/24 11:30
     **/
    BizFlowRlzyLzsqb queryEntity(String id);


    /**
     * 离职台账导出
     * @param bizFlowRlzyLzsqbExportParam
     * @param response
     * @throws IOException
     */
    void exportRlzyLzsqb(BizFlowRlzyLzsqbExportParam bizFlowRlzyLzsqbExportParam, HttpServletResponse response) throws IOException;
}
