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
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.stream.StreamUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.modular.file.entity.DevFile;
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
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.dev.api.DevFileApi;
import vip.xiaonuo.ten.api.TenApi;

import java.io.File;
import java.io.IOException;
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
            //获取子集


            // 如果当前用户没有权限访问该分类，直接返回空分页
            if (CollUtil.isNotEmpty(fileCategoryIdsByPermission) && !fileCategoryIdsByPermission.contains(bizFileCategory.getId())) {
                return new Page<>();
            }

            // 获取当前分类及其所有子分类的ID
            HashSet<String> categoryIds = getAllChildCategoryIds(bizFileCategory.getId(), fileCategoryIdsByPermission);

            // 如果分类ID集合为空，返回空分页
            if (CollUtil.isEmpty(categoryIds)) {
                return new Page<>();
            }

            // 添加分类ID查询条件
            queryWrapper.lambda().in(BizFile::getCategoryId, categoryIds);
        } else {
            // 如果没有传入分类ID，只查询有权限的分类
            if (CollUtil.isNotEmpty(fileCategoryIdsByPermission)) {
                queryWrapper.lambda().in(BizFile::getCategoryId, fileCategoryIdsByPermission);
            } else {
                return new Page<>();
            }
        }
        // 排序逻辑
        if (ObjectUtil.isAllNotEmpty(bizFilePageParam.getSortField(), bizFilePageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFilePageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFilePageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFilePageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFile::getId);
        }

        // 分页查询
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    /**
     * 递归获取指定分类ID的所有子分类ID（包括自身）
     *
     * @param categoryId            当前分类ID
     * @param fileCategoryIdsByPermission 有权限的分类ID列表
     * @return 所有子分类ID集合
     */
    private HashSet<String> getAllChildCategoryIds(String categoryId, List<String> fileCategoryIdsByPermission) {
        HashSet<String> categoryIds = new HashSet<>();
        // 添加当前分类ID
        categoryIds.add(categoryId);

        // 查询当前分类的直接子分类
        List<BizFileCategory> childCategories = bizFileCategoryService.getChildCategories(categoryId);

        // 递归处理子分类
        for (BizFileCategory childCategory : childCategories) {
            // 如果用户有权限访问该子分类
            if (CollUtil.isEmpty(fileCategoryIdsByPermission) || fileCategoryIdsByPermission.contains(childCategory.getId())) {
                categoryIds.addAll(getAllChildCategoryIds(childCategory.getId(), fileCategoryIdsByPermission));
            }
        }

        return categoryIds;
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


        // 定义存储的url，本地文件返回文件实际路径，其他引擎返回网络地址
        String fileID;

        // 根据引擎类型执行不同方法
        if(engine.equals(BizFileTypeEnum.LOCAL.getValue())) {

            // 使用固定名称defaultBucketName
            fileID = devFileApi.storageFileWithReturnIdLocal(file);
        } else if(engine.equals(BizFileTypeEnum.ALIYUN.getValue())) {

            // 使用阿里云默认配置的bucketName
//            bucketName = devFileApi..getDefaultBucketName();
            fileID = devFileApi.storageFileWithReturnIdAliyun(file);
        } else if(engine.equals(BizFileTypeEnum.TENCENT.getValue())) {

            // 使用腾讯云默认配置的bucketName
//            bucketName = DevFileTencentUtil.getDefaultBucketName();
            fileID = devFileApi.storageFileWithReturnIdTencent(file);
        } else if(engine.equals(BizFileTypeEnum.MINIO.getValue())) {

            // 使用MINIO默认配置的bucketName
//            bucketName = DevFileMinIoUtil.getDefaultBucketName();
            fileID = devFileApi.storageFileWithReturnIdMinio(file);
        } else {
            throw new CommonException("不支持的文件引擎：{}", engine);
        }
        JSONObject fileInfoById = devFileApi.getFileInfoById(fileID);
        DevFile devFile = JSONUtil.toBean(fileInfoById, DevFile.class);
        // 将文件信息保存到数据库
        BizFile bizFile = BeanUtil.toBean(devFile, BizFile.class);
        if (ObjectUtil.isEmpty(bizFile.getCategoryId()) ||ObjectUtil.equal(bizFile.getCategoryId(),"undefined") ){
            String rootId = bizFileCategoryService.getRootId();
            bizFile.setCategoryId(rootId);
        }else {
            bizFile.setCategoryId(categoryId);
        }

        this.save(bizFile);
        return bizFile;
    }

    @Override
    public void download(BizFileIdParam devFileIdParam, HttpServletResponse response) throws IOException {
        BizFile devFile;
        try {
            devFile = this.queryEntity(devFileIdParam.getId());
        } catch (Exception e) {
            CommonResponseUtil.renderError(response, e.getMessage());
            return;
        }
//        if(!devFile.getEngine().equals(DevFileEngineTypeEnum.LOCAL.getValue())) {
//            CommonResponseUtil.renderError(response, "非本地文件不支持此方式下载，id值为：" + devFile.getId());
//            return;
//        }
        File file = FileUtil.file(devFile.getStoragePath());
        if(!FileUtil.exist(file)) {
            CommonResponseUtil.renderError(response, "找不到存储的文件，id值为：" + devFile.getId() + ",地址为: " +file.getPath());
            return;
        }
        CommonDownloadUtil.download(devFile.getName(), IoUtil.readBytes(FileUtil.getInputStream(file)), response);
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
    public String genFileKey(String fileId, MultipartFile file) {

        // 获取文件原始名称
        String originalFileName = file.getOriginalFilename();

        // 获取文件后缀
        String fileSuffix = FileUtil.getSuffix(originalFileName);

        // 生成文件的对象名称，格式如:1377109572375810050.docx
        String fileObjectName = fileId + StrUtil.DOT + fileSuffix;

        // 获取日期文件夹，格式如，2021/10/11/
        String dateFolderPath = DateUtil.thisYear() + StrUtil.SLASH +
                (DateUtil.thisMonth() + 1) + StrUtil.SLASH +
                DateUtil.thisDayOfMonth() + StrUtil.SLASH;

        // 返回
        return dateFolderPath + fileObjectName;
    }
}

