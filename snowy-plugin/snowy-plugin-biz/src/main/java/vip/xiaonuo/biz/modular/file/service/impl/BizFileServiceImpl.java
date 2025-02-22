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
package vip.xiaonuo.biz.modular.file.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.stream.StreamUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.file.enums.BizFileTypeEnum;
import vip.xiaonuo.biz.modular.filecategory.entity.BizFileCategory;
import vip.xiaonuo.biz.modular.filecategory.enums.BizFileCategoryEnum;
import vip.xiaonuo.biz.modular.filecategory.service.BizFileCategoryService;
import vip.xiaonuo.biz.modular.relation.enums.BizRelationCategoryEnum;
import vip.xiaonuo.biz.modular.relation.service.BizRelationService;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.file.entity.BizFile;
import vip.xiaonuo.biz.modular.file.mapper.BizFileMapper;
import vip.xiaonuo.biz.modular.file.param.BizFileAddParam;
import vip.xiaonuo.biz.modular.file.param.BizFileEditParam;
import vip.xiaonuo.biz.modular.file.param.BizFileIdParam;
import vip.xiaonuo.biz.modular.file.param.BizFilePageParam;
import vip.xiaonuo.biz.modular.file.service.BizFileService;
import vip.xiaonuo.common.prop.CommonProperties;
import vip.xiaonuo.dev.api.DevFileApi;
import vip.xiaonuo.ten.api.TenApi;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.List;

/**
 * OA文件Service接口实现类
 *
 * @author wsx
 * @date  2025/01/20 15:45
 **/
@Service
public class BizFileServiceImpl extends ServiceImpl<BizFileMapper, BizFile> implements BizFileService {

    @Resource
    private DevFileApi devFileApi;

    @Resource
    private TenApi tenApi;


    @Resource
    private BizFileCategoryService bizFileCategoryService;


    @Resource
    private CommonProperties commonProperties;

    @Resource
    private BizRelationService bizRelationService;

    @Override
    public Page<BizFile> page(BizFilePageParam bizFilePageParam) {
        QueryWrapper<BizFile> queryWrapper = new QueryWrapper<BizFile>().checkSqlInjection();
        List<String> fileCategoryIdsByPermission = bizFileCategoryService.getFileCategoryIdsByPermission();
        if (ObjectUtil.isNotEmpty(bizFilePageParam.getCategoryId())){
            BizFileCategory bizFileCategory = bizFileCategoryService.queryEntity(bizFilePageParam.getCategoryId());
            if (!ObjectUtil.equal(bizFileCategory.getParentId(),0)){
                if (CollUtil.isNotEmpty(fileCategoryIdsByPermission)){
                    if (fileCategoryIdsByPermission.contains(bizFileCategory.getId())) {
//                        HashSet<String> ids = bizFileCategoryService.getFileCategoryIdsById(bizFilePageParam.getCategoryId());
                        queryWrapper.lambda().eq(BizFile::getCategoryId, bizFileCategory.getId());
                    }

                }else {
                    return new Page<>();
                }
                HashSet<String> ids = bizFileCategoryService.getFileCategoryIdsById(bizFilePageParam.getCategoryId());
                queryWrapper.lambda().in(BizFile::getCategoryId, ids);
            }else {
                if (CollUtil.isNotEmpty(fileCategoryIdsByPermission)){
                    queryWrapper.lambda().in(BizFile::getCategoryId, fileCategoryIdsByPermission);
                }else {
                    return new Page<>();
                }
            }
        }else {
            if (CollUtil.isNotEmpty(fileCategoryIdsByPermission)){
                queryWrapper.lambda().in(BizFile::getCategoryId, fileCategoryIdsByPermission);
            }else {
                return new Page<>();
            }
        }
        if(ObjectUtil.isAllNotEmpty(bizFilePageParam.getSortField(), bizFilePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFilePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFilePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFilePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFile::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFileAddParam bizFileAddParam) {
        checkPermission(bizFileAddParam.getCategoryId());
        BizFile bizFile = BeanUtil.toBean(bizFileAddParam, BizFile.class);
        this.save(bizFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFileEditParam bizFileEditParam) {
        checkPermission(bizFileEditParam.getCategoryId());
        BizFile bizFile = this.queryEntity(bizFileEditParam.getId());
        BeanUtil.copyProperties(bizFileEditParam, bizFile);
        this.updateById(bizFile);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFileIdParam> bizFileIdParamList) {
        List<BizFile> bizFiles = this.listByIds(CollStreamUtil.toList(bizFileIdParamList, BizFileIdParam::getId));
        if (CollUtil.isNotEmpty(bizFiles)){
            checkPermission(bizFiles.get(0).getCategoryId());
        }
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFileIdParamList, BizFileIdParam::getId));
    }

    @Override
    public BizFile detail(BizFileIdParam bizFileIdParam) {
        return this.queryEntity(bizFileIdParam.getId());
    }

    @Override
    public BizFile queryEntity(String id) {
        BizFile bizFile = this.getById(id);
        if(ObjectUtil.isEmpty(bizFile)) {
            throw new CommonException("OA文件不存在，id值为：{}", id);
        }
        return bizFile;
    }

    @Override
    public BizFile uploadReturnUrl(String categoryId,String engine, MultipartFile file) {
        // 如果引擎为空，默认使用本地
        if(ObjectUtil.isEmpty(engine)) {
            engine = BizFileTypeEnum.LOCAL.getValue();
        }

        // 生成id
        String fileId = IdWorker.getIdStr();

        // 存储桶名称
        String bucketName;

        // 定义存储的url，本地文件返回文件实际路径，其他引擎返回网络地址
        String storageUrl;

        // 根据引擎类型执行不同方法
        if(engine.equals(BizFileTypeEnum.LOCAL.getValue())) {

            // 使用固定名称defaultBucketName
            bucketName = "defaultBucketName";
            storageUrl = devFileApi.storageFileWithReturnUrlLocal(file);
        } else if(engine.equals(BizFileTypeEnum.ALIYUN.getValue())) {

            // 使用阿里云默认配置的bucketName
//            bucketName = devFileApi..getDefaultBucketName();
            storageUrl = devFileApi.storageFileWithReturnUrlAliyun(file);
        } else if(engine.equals(BizFileTypeEnum.TENCENT.getValue())) {

            // 使用腾讯云默认配置的bucketName
//            bucketName = DevFileTencentUtil.getDefaultBucketName();
            storageUrl = devFileApi.storageFileWithReturnUrlTencent(file);
        } else if(engine.equals(BizFileTypeEnum.MINIO.getValue())) {

            // 使用MINIO默认配置的bucketName
//            bucketName = DevFileMinIoUtil.getDefaultBucketName();
            storageUrl = devFileApi.storageFileWithReturnUrlMinio(file);
        } else {
            throw new CommonException("不支持的文件引擎：{}", engine);
        }

        // 将文件信息保存到数据库
        BizFile devFile = new BizFile();

        // 设置文件id
        devFile.setId(fileId);

        // 设置存储引擎类型
//        devFile.setEngine(engine);
//        devFile.setBucket(bucketName);
        devFile.setName(file.getOriginalFilename());
        String suffix = ObjectUtil.isNotEmpty(file.getOriginalFilename())?StrUtil.subAfter(file.getOriginalFilename(),
                StrUtil.DOT, true):null;
        devFile.setSuffix(suffix);
        devFile.setSizeKb(Convert.toStr(NumberUtil.div(new BigDecimal(file.getSize()), BigDecimal.valueOf(1024))
                .setScale(0,  RoundingMode.HALF_UP )));
        devFile.setSizeInfo(FileUtil.readableFileSize(file.getSize()));
        devFile.setObjName(ObjectUtil.isNotEmpty(devFile.getSuffix())?fileId + StrUtil.DOT + devFile.getSuffix():null);
        devFile.setCategoryId(categoryId);
        // 如果是图片，则压缩生成缩略图
        if(ObjectUtil.isNotEmpty(suffix)) {
            if(isPic(suffix)) {
                try {
                    devFile.setThumbnail(ImgUtil.toBase64DataUri(ImgUtil.scale(ImgUtil.toImage(file.getBytes()),
                            100, 100, null), suffix));
                } catch (Exception ignored) {
                }
            }
        }
        // 存储路径
        devFile.setStoragePath(storageUrl);

        // 定义下载地址
        String downloadUrl;

        // 下载路径，注意：本地文件下载地址设置为下载接口地址 + 文件id
        if(engine.equals(BizFileTypeEnum.LOCAL.getValue())) {
            String apiUrl = commonProperties.getBackendUrl();
            if(ObjectUtil.isEmpty(apiUrl)) {
                throw new CommonException("后端域名地址未正确配置：config.common.backend-url为空");
            }
            downloadUrl= apiUrl + "/dev/file/download?id=" + fileId + "&Domain=" + tenApi.getCurrentTenDomain();
        } else {
            // 阿里云、腾讯云、MINIO可以直接使用存储地址（公网）作为下载地址
            downloadUrl= storageUrl;
            devFile.setDownloadPath(devFile.getStoragePath());
        }
        devFile.setDownloadPath(downloadUrl);
        this.save(devFile);
        return devFile;
    }


    /**
     * 根据文件后缀判断是否图片
     *
     * @author xuyuxiang
     * @date 2020/7/6 15:31
     */
    private static boolean isPic(String fileSuffix) {
        fileSuffix = fileSuffix.toLowerCase();
        return ImgUtil.IMAGE_TYPE_GIF.equals(fileSuffix)
                || ImgUtil.IMAGE_TYPE_JPG.equals(fileSuffix)
                || ImgUtil.IMAGE_TYPE_JPEG.equals(fileSuffix)
                || ImgUtil.IMAGE_TYPE_BMP.equals(fileSuffix)
                || ImgUtil.IMAGE_TYPE_PNG.equals(fileSuffix)
                || ImgUtil.IMAGE_TYPE_PSD.equals(fileSuffix);
    }

    /**
     * 校验权限
     */
    private void checkPermission(String categoryId) {
        String currentId = StpLoginUserUtil.getLoginUser().getId();
        if (currentId == null) {
            throw new CommonException("无法获取当前登录用户信息");
        }
        BizFileCategory bizFileCategory = bizFileCategoryService.queryEntity(categoryId);
        if (!bizFileCategory.getParentId().equals("0")){
            List<String> ids = bizRelationService.getRelationTargetIdListByObjectIdAndCategory(categoryId, BizRelationCategoryEnum.BIZ_FILE_CATEGORY_USER.getValue());
            if (!ids.contains(currentId)) {
                throw new CommonException("当前用户没有权限在该分类操作文件");
            }
        }
    }
}

