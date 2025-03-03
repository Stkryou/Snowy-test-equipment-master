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
package vip.xiaonuo.biz.modular.file.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.biz.modular.file.entity.BizFile;
import vip.xiaonuo.biz.modular.file.param.BizFileAddParam;
import vip.xiaonuo.biz.modular.file.param.BizFileEditParam;
import vip.xiaonuo.biz.modular.file.param.BizFileIdParam;
import vip.xiaonuo.biz.modular.file.param.BizFilePageParam;

import java.io.IOException;
import java.util.List;

/**
 * OA文件Service接口
 *
 * @author wsx
 * @date  2025/01/20 15:45
 **/
public interface BizFileService extends IService<BizFile> {

    /**
     * 获取OA文件分页
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    Page<BizFile> page(BizFilePageParam bizFilePageParam);

    /**
     * 添加OA文件
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    void add(BizFileAddParam bizFileAddParam);

    /**
     * 编辑OA文件
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    void edit(BizFileEditParam bizFileEditParam);

    /**
     * 删除OA文件
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    void delete(List<BizFileIdParam> bizFileIdParamList);

    /**
     * 获取OA文件详情
     *
     * @author wsx
     * @date  2025/01/20 15:45
     */
    BizFile detail(BizFileIdParam bizFileIdParam);

    /**
     * 获取OA文件详情
     *
     * @author wsx
     * @date  2025/01/20 15:45
     **/
    BizFile queryEntity(String id);


    BizFile uploadReturnUrl(String categoryId,String engine, MultipartFile file);

    void download(BizFileIdParam devFileIdParam, HttpServletResponse response) throws IOException;
}
