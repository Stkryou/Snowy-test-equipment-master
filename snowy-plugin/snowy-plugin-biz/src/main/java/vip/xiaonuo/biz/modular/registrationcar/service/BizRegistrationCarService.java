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
package vip.xiaonuo.biz.modular.registrationcar.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.registrationcar.entity.BizRegistrationCar;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarAddParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarEditParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarIdParam;
import vip.xiaonuo.biz.modular.registrationcar.param.BizRegistrationCarPageParam;

import java.util.List;

/**
 * 用车登记Service接口
 *
 * @author yjy
 * @date  2025/01/21 15:49
 **/
public interface BizRegistrationCarService extends IService<BizRegistrationCar> {

    /**
     * 获取用车登记分页
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    Page<BizRegistrationCar> page(BizRegistrationCarPageParam bizRegistrationCarPageParam);

    /**
     * 添加用车登记
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    void add(BizRegistrationCarAddParam bizRegistrationCarAddParam);

    /**
     * 编辑用车登记
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    void edit(BizRegistrationCarEditParam bizRegistrationCarEditParam);

    /**
     * 删除用车登记
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    void delete(List<BizRegistrationCarIdParam> bizRegistrationCarIdParamList);

    /**
     * 获取用车登记详情
     *
     * @author yjy
     * @date  2025/01/21 15:49
     */
    BizRegistrationCar detail(BizRegistrationCarIdParam bizRegistrationCarIdParam);

    /**
     * 获取用车登记详情
     *
     * @author yjy
     * @date  2025/01/21 15:49
     **/
    BizRegistrationCar queryEntity(String id);

}
