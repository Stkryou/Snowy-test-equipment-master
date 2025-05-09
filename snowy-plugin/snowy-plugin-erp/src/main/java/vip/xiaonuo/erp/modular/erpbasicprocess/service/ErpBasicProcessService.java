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
package vip.xiaonuo.erp.modular.erpbasicprocess.service;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.erp.modular.erpbasicprocess.entity.ErpBasicProcess;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessAddParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessEditParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessIdParam;
import vip.xiaonuo.erp.modular.erpbasicprocess.param.ErpBasicProcessPageParam;

import java.util.List;

/**
 * ERP基础数据生产工序表Service接口
 *
 * @author zhangp
 * @date  2025/04/28 17:10
 **/
public interface ErpBasicProcessService extends IService<ErpBasicProcess> {

    /**
     * 获取ERP基础数据生产工序表分页
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    Page<ErpBasicProcess> page(ErpBasicProcessPageParam erpBasicProcessPageParam);

    /**
     * 添加ERP基础数据生产工序表
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    void add(ErpBasicProcessAddParam erpBasicProcessAddParam);

    /**
     * 编辑ERP基础数据生产工序表
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    void edit(ErpBasicProcessEditParam erpBasicProcessEditParam);

    /**
     * 删除ERP基础数据生产工序表
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    void delete(List<ErpBasicProcessIdParam> erpBasicProcessIdParamList);

    /**
     * 获取ERP基础数据生产工序表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     */
    ErpBasicProcess detail(ErpBasicProcessIdParam erpBasicProcessIdParam);

    /**
     * 获取ERP基础数据生产工序表详情
     *
     * @author zhangp
     * @date  2025/04/28 17:10
     **/
    ErpBasicProcess queryEntity(String id);

    JSONObject importProcess(MultipartFile file);

}
