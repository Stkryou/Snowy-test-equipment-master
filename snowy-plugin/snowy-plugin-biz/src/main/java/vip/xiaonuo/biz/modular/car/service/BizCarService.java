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
package vip.xiaonuo.biz.modular.car.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.car.entity.BizCar;
import vip.xiaonuo.biz.modular.car.param.BizCarAddParam;
import vip.xiaonuo.biz.modular.car.param.BizCarEditParam;
import vip.xiaonuo.biz.modular.car.param.BizCarIdParam;
import vip.xiaonuo.biz.modular.car.param.BizCarPageParam;

import java.util.List;

/**
 * 车辆信息 Service接口
 *
 * @author yjy
 * @date  2025/01/21 12:15
 **/
public interface BizCarService extends IService<BizCar> {

    /**
     * 获取车辆信息 分页
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    Page<BizCar> page(BizCarPageParam bizCarPageParam);

    /**
     * 添加车辆信息 
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    void add(BizCarAddParam bizCarAddParam);

    /**
     * 编辑车辆信息 
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    void edit(BizCarEditParam bizCarEditParam);

    /**
     * 删除车辆信息 
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    void delete(List<BizCarIdParam> bizCarIdParamList);

    /**
     * 获取车辆信息 详情
     *
     * @author yjy
     * @date  2025/01/21 12:15
     */
    BizCar detail(BizCarIdParam bizCarIdParam);

    /**
     * 获取车辆信息 详情
     *
     * @author yjy
     * @date  2025/01/21 12:15
     **/
    BizCar queryEntity(String id);

    /**
     * 获取有效车辆信息
     *
     * @author yong
     * @date  2025/02/17 16:15
     */
    List<BizCar> validList();

}
