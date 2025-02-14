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
package vip.xiaonuo.biz.modular.sealborrow.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import vip.xiaonuo.biz.modular.sealborrow.entity.BizSealBorrow;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowAddParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowEditParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowIdParam;
import vip.xiaonuo.biz.modular.sealborrow.param.BizSealBorrowPageParam;

import java.util.List;

/**
 * 印章借用Service接口
 *
 * @author wsx
 * @date  2025/01/24 14:41
 **/
public interface BizSealBorrowService extends IService<BizSealBorrow> {

    /**
     * 获取印章借用分页
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    Page<BizSealBorrow> page(BizSealBorrowPageParam bizSealBorrowPageParam);

    /**
     * 添加印章借用
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    void add(BizSealBorrowAddParam bizSealBorrowAddParam);

    /**
     * 编辑印章借用
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    void edit(BizSealBorrowEditParam bizSealBorrowEditParam);

    /**
     * 删除印章借用
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    void delete(List<BizSealBorrowIdParam> bizSealBorrowIdParamList);

    /**
     * 获取印章借用详情
     *
     * @author wsx
     * @date  2025/01/24 14:41
     */
    BizSealBorrow detail(BizSealBorrowIdParam bizSealBorrowIdParam);

    /**
     * 获取印章借用详情
     *
     * @author wsx
     * @date  2025/01/24 14:41
     **/
    BizSealBorrow queryEntity(String id);

    void sealReturn(BizSealBorrowIdParam bizSealBorrowIdParam);
}
