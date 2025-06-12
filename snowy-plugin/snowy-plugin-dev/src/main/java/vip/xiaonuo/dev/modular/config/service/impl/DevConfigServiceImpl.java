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
package vip.xiaonuo.dev.modular.config.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.cache.CommonCacheOperator;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.dev.modular.config.entity.DevConfig;
import vip.xiaonuo.dev.modular.config.enums.DevConfigCategoryEnum;
import vip.xiaonuo.dev.modular.config.mapper.DevConfigMapper;
import vip.xiaonuo.dev.modular.config.param.*;
import vip.xiaonuo.dev.modular.config.service.DevConfigService;
import vip.xiaonuo.dev.modular.file.enums.DevFileEngineTypeEnum;
import vip.xiaonuo.dev.modular.file.param.DevFileIdParam;
import vip.xiaonuo.dev.modular.file.service.DevFileService;
import vip.xiaonuo.ten.api.TenApi;

import javax.validation.Valid;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 配置Service接口实现类
 *
 * @author xuyuxiang
 * @date 2022/4/22 10:41
 **/
@Service
public class DevConfigServiceImpl extends ServiceImpl<DevConfigMapper, DevConfig> implements DevConfigService {

    private static final String CONFIG_CACHE_KEY = "dev-config:";

    private static final String SNOWY_SYS_DEFAULT_PASSWORD_KEY = "SNOWY_SYS_DEFAULT_PASSWORD";

    @Autowired
    private DevFileService fileService;

    @Resource
    private TenApi tenApi;

    @Resource
    private CommonCacheOperator commonCacheOperator;

    @Override
    public String getValueByKey(String key) {
        // 缓存的键前缀
        String cacheKeyPrefix = CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":";

        // 从缓存中取
        Object cacheValue = commonCacheOperator.get(cacheKeyPrefix + key);
        if(ObjectUtil.isNotEmpty(cacheValue)) {
            return Convert.toStr(cacheValue);
        }
        DevConfig devConfig = this.getOne(new LambdaQueryWrapper<DevConfig>().eq(DevConfig::getConfigKey, key));
        if(ObjectUtil.isNotEmpty(devConfig)) {
            // 更新到缓存
            commonCacheOperator.put(cacheKeyPrefix + key, devConfig.getConfigValue());
            return devConfig.getConfigValue();
        }
        return null;
    }

    @Override
    public Page<DevConfig> page(DevConfigPageParam devConfigPageParam) {
        QueryWrapper<DevConfig> queryWrapper = new QueryWrapper<DevConfig>().checkSqlInjection();
        // 查询部分字段
        queryWrapper.lambda().select(DevConfig::getId, DevConfig::getConfigKey, DevConfig::getConfigValue,
                DevConfig::getCategory, DevConfig::getRemark, DevConfig::getSortCode);
        if(ObjectUtil.isNotEmpty(devConfigPageParam.getSearchKey())) {
            queryWrapper.lambda().like(DevConfig::getConfigKey, devConfigPageParam.getSearchKey());
        }
        if(ObjectUtil.isAllNotEmpty(devConfigPageParam.getSortField(), devConfigPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(devConfigPageParam.getSortOrder());
            queryWrapper.orderBy(true, devConfigPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(devConfigPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(DevConfig::getSortCode);
        }
        queryWrapper.lambda().eq(DevConfig::getCategory, DevConfigCategoryEnum.BIZ_DEFINE.getValue());
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public List<DevConfig> sysBaseList() {
        DevConfigListParam devConfigListParam = new DevConfigListParam();
        devConfigListParam.setCategory(DevConfigCategoryEnum.SYS_BASE.getValue());
        return this.list(devConfigListParam).stream().filter(devConfig -> !devConfig.getConfigKey()
                .equals(SNOWY_SYS_DEFAULT_PASSWORD_KEY)).collect(Collectors.toList());
    }

    @Override
    public List<DevConfig> list(DevConfigListParam devConfigListParam) {
        LambdaQueryWrapper<DevConfig> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 查询部分字段
        lambdaQueryWrapper.select(DevConfig::getId, DevConfig::getConfigKey, DevConfig::getConfigValue,
                DevConfig::getCategory, DevConfig::getSortCode);
        if(ObjectUtil.isNotEmpty(devConfigListParam.getCategory())) {
            lambdaQueryWrapper.eq(DevConfig::getCategory, devConfigListParam.getCategory());
        }
        return this.list(lambdaQueryWrapper);
    }

    @Override
    public void add(DevConfigAddParam devConfigAddParam) {
        checkParam(devConfigAddParam);
        DevConfig devConfig = BeanUtil.toBean(devConfigAddParam, DevConfig.class);
        devConfig.setCategory(DevConfigCategoryEnum.BIZ_DEFINE.getValue());
        this.save(devConfig);
    }

    private void checkParam(DevConfigAddParam devConfigAddParam) {
        boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                .eq(DevConfig::getConfigKey, devConfigAddParam.getConfigKey())) > 0;
        if (hasSameConfig) {
            throw new CommonException("存在重复的配置，配置键为：{}", devConfigAddParam.getConfigKey());
        }
    }

    @Override
    public void edit(DevConfigEditParam devConfigEditParam) {
        DevConfig devConfig = this.queryEntity(devConfigEditParam.getId());
        checkParam(devConfigEditParam);
        BeanUtil.copyProperties(devConfigEditParam, devConfig);
        devConfig.setCategory(DevConfigCategoryEnum.BIZ_DEFINE.getValue());
        this.updateById(devConfig);
        // 移除对应的缓存
        commonCacheOperator.remove(CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":" + devConfig.getConfigKey());
    }

    private void checkParam(DevConfigEditParam devConfigEditParam) {
        boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                .eq(DevConfig::getConfigKey, devConfigEditParam.getConfigKey())
                .ne(DevConfig::getId, devConfigEditParam.getId())) > 0;
        if (hasSameConfig) {
            throw new CommonException("存在重复的配置，配置键为：{}", devConfigEditParam.getConfigKey());
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<DevConfigIdParam> devConfigIdParamList) {
        List<String> devConfigIdList = CollStreamUtil.toList(devConfigIdParamList, DevConfigIdParam::getId);
        if(ObjectUtil.isNotEmpty(devConfigIdList)) {
            List<DevConfig> devConfigList = this.listByIds(devConfigIdList);
            if(ObjectUtil.isNotEmpty(devConfigList)) {
                List<String> devConfigResultList = CollectionUtil.newArrayList(devConfigList.stream()
                        .map(DevConfig::getCategory).collect(Collectors.toSet()));
                if (devConfigResultList.size() != 1 || !devConfigResultList.get(0).equals(DevConfigCategoryEnum.BIZ_DEFINE.getValue())) {
                    throw new CommonException("不可删除系统内置配置");
                }
                List<DevConfig> deleteDevConfigList = this.listByIds(devConfigIdList);
                // 执行删除
                this.removeByIds(devConfigIdList);

                deleteDevConfigList.forEach(devConfig -> {
                    // 移除对应的缓存
                    commonCacheOperator.remove(CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":" + devConfig.getConfigKey());
                });
            }
        }
    }

    @Override
    public DevConfig detail(DevConfigIdParam devConfigIdParam) {
        return this.queryEntity(devConfigIdParam.getId());
    }

    @Override
    public DevConfig queryEntity(String id) {
        DevConfig devConfig = this.getById(id);
        if(ObjectUtil.isEmpty(devConfig)) {
            throw new CommonException("配置不存在，id值为：{}", id);
        }
        return devConfig;
    }

    @Override
    public void editBatch(List<DevConfigBatchParam> devConfigBatchParamList) {
        devConfigBatchParamList.forEach(devConfigBatchParam -> {
            // 检查配置项是否存在
            DevConfig existingConfig = this.getOne(new LambdaQueryWrapper<DevConfig>()
                    .eq(DevConfig::getConfigKey, devConfigBatchParam.getConfigKey()));
            
            if (existingConfig != null) {
                // 配置项存在，执行更新操作
                this.update(new LambdaUpdateWrapper<DevConfig>()
                        .eq(DevConfig::getConfigKey, devConfigBatchParam.getConfigKey())
                        .set(DevConfig::getConfigValue, devConfigBatchParam.getConfigValue())
                       );
            } else {
                // 配置项不存在，执行添加操作
                DevConfig newConfig = new DevConfig();
                newConfig.setConfigKey(devConfigBatchParam.getConfigKey());
                newConfig.setConfigValue(devConfigBatchParam.getConfigValue());
                newConfig.setCategory(devConfigBatchParam.getCategory());
                this.save(newConfig);
            }
            
            // 移除对应的缓存
            commonCacheOperator.remove(CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":" + devConfigBatchParam.getConfigKey());
        });
    }

    @Override
    public JSONObject videoConfig(DevConfigVideoParam videoParam, MultipartFile file){
        if(videoParam.getVideoState()){
            //编辑
            DevConfig devConfig = this.queryEntity(videoParam.getId());
            //是否可配置
            JSONObject value = new JSONObject(devConfig.getConfigValue());
            if(value.containsKey("videoUrl")){
                String videoUrl = value.getStr("videoUrl");
                if(!videoUrl.equals("未配置")){
                    return JSONUtil.createObj().set("sucess", "操作失败，该视频已配置");
                }
            }

            String fileUrl = fileService.uploadReturnUrlPreview(DevFileEngineTypeEnum.LOCAL.getValue(), file);
            String fileName = file.getOriginalFilename();

            JSONObject jsonObject = JSONUtil.createObj().set("videoUrl", fileUrl)
                    .set("videoName", fileName);

            videoParam.setConfigValue(jsonObject.toString());
            //检查
            boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                    .eq(DevConfig::getConfigKey, videoParam.getConfigKey())
                    .ne(DevConfig::getId, videoParam.getId())) > 0;
            if (hasSameConfig) {
                throw new CommonException("存在重复的配置，配置键为：{}", videoParam.getConfigKey());
            }
            //存储
            BeanUtil.copyProperties(videoParam, devConfig);
            devConfig.setCategory(DevConfigCategoryEnum.BIZ_DEFINE.getValue());
            this.updateById(devConfig);

            return JSONUtil.createObj().set("sucess", "操作成功");
            // 移除对应的缓存
//            commonCacheOperator.remove(CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":" + devConfig.getConfigKey());

        }else{
            //新增
            videoParam.setId(null);

            //检查
            boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                    .eq(DevConfig::getConfigKey, videoParam.getConfigKey())) > 0;
            if (hasSameConfig) {
                throw new CommonException("存在重复的配置，配置键为：{}", videoParam.getConfigKey());
            }
            //存储
            String fileUrl = fileService.uploadReturnUrlPreview(DevFileEngineTypeEnum.LOCAL.getValue(), file);
            String fileName = file.getOriginalFilename();

            JSONObject jsonObject = JSONUtil.createObj().set("videoUrl", fileUrl)
                    .set("videoName", fileName);

            videoParam.setConfigValue(jsonObject.toString());

            DevConfig devConfig = BeanUtil.toBean(videoParam, DevConfig.class);
            devConfig.setCategory(DevConfigCategoryEnum.BIZ_DEFINE.getValue());
            this.save(devConfig);

            return JSONUtil.createObj().set("sucess", "操作成功");
        }
    }

    @Override
    public JSONObject deleteVideo(DevConfigVideoParam videoParam)  throws URISyntaxException{
        //编辑
        DevConfig devConfig = this.queryEntity(videoParam.getId());
        if(ObjectUtil.isEmpty(devConfig.getConfigValue())){
            return JSONUtil.createObj().set("error", "要删除的视频不存在");
        }

        //检查
        boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                .eq(DevConfig::getConfigKey, videoParam.getConfigKey())
                .ne(DevConfig::getId, videoParam.getId())) > 0;
        if (hasSameConfig) {
            throw new CommonException("存在重复的配置，配置键为：{}", videoParam.getConfigKey());
        }

        //删除视频

        // 1. 解析JSON
        JSONObject jsonObject = new JSONObject(devConfig.getConfigValue());
        String videoUrl = jsonObject.getStr("videoUrl");

        // 2. 从URL中提取id
        String id = getIdFromUrl(videoUrl);

        DevFileIdParam fileIdParam = new DevFileIdParam();
        fileIdParam.setId(id);
        List<DevFileIdParam> idList = new ArrayList<DevFileIdParam>();
        idList.add(fileIdParam);
        //是否删除放在本地/服务器的文件？
        fileService.deleteLocal(idList);
        //删除数据库记录
        fileService.delete(idList);


        //更新索引信息
        String fileUrl = "未配置";
        String fileName = "未配置";
        JSONObject configValue = JSONUtil.createObj().set("videoUrl", fileUrl)
                .set("videoName", fileName);
        devConfig.setConfigValue(configValue.toString());
        this.updateById(devConfig);

        return JSONUtil.createObj().set("sucess", "操作成功");
        // 移除对应的缓存
//        commonCacheOperator.remove(CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":" + devConfig.getConfigKey());
    }

    @Override
    public void imgConfig(DevConfigImgParam imgParam, MultipartFile[] files) throws URISyntaxException {
        if(imgParam.getImgState()){
            //编辑
            DevConfig devConfig = this.queryEntity(imgParam.getId());
            if(ObjectUtil.isEmpty(devConfig)){
                return;
            }
            //检查
            boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                    .eq(DevConfig::getConfigKey, imgParam.getConfigKey())
                    .ne(DevConfig::getId, imgParam.getId())) > 0;
            if (hasSameConfig) {
                throw new CommonException("存在重复的配置，配置键为：{}", imgParam.getConfigKey());
            }
            // 1. 从 devConfig 获取 configValue 的 JSON 字符串--原有的，要增加
            String configValueStr = devConfig.getConfigValue();

            // 2. 将 JSON 字符串解析为 List<JSONObject>
            List<JSONObject> jsonObjectList = new JSONArray(configValueStr).toList(JSONObject.class);

            //3.添加
            for(MultipartFile file : files){
                String fileUrl = fileService.uploadReturnUrlPreview(DevFileEngineTypeEnum.LOCAL.getValue(), file);
                String devFileId = getIdFromUrl(fileUrl);

                jsonObjectList.add(JSONUtil.createObj().set(devFileId, fileUrl));
            }

            devConfig.setConfigValue(jsonObjectList.toString());

            this.updateById(devConfig);


        }else{
            //新增
            imgParam.setId(null);

            //检查
            boolean hasSameConfig = this.count(new LambdaQueryWrapper<DevConfig>()
                    .eq(DevConfig::getConfigKey, imgParam.getConfigKey())) > 0;
            if (hasSameConfig) {
                throw new CommonException("存在重复的配置，配置键为：{}", imgParam.getConfigKey());
            }

            List<JSONObject> jsonObjectList = new ArrayList<>();
            for(MultipartFile file : files){
                String fileUrl = fileService.uploadReturnUrlPreview(DevFileEngineTypeEnum.LOCAL.getValue(), file);
                String devFileId = getIdFromUrl(fileUrl);

                jsonObjectList.add(JSONUtil.createObj().set(devFileId, fileUrl));
            }

            imgParam.setConfigValue(jsonObjectList.toString());

            DevConfig devConfig = BeanUtil.toBean(imgParam, DevConfig.class);
            devConfig.setCategory(DevConfigCategoryEnum.BIZ_DEFINE.getValue());
            this.save(devConfig);


        }
    }

    private String getIdFromUrl(String url) throws URISyntaxException {
        String id = "";
        String query = new URI(url).getQuery();
        String[] params = query.split("&");
        for (String param : params) {
            String[] keyValue = param.split("=");
            if (keyValue[0].equals("id")) {
                id = keyValue[1];
                System.out.println("ID: " + id); // 输出: ID: 1930924877334708225
                break;
            }
        }
        return id;
    }

    @Override
    public JSONObject imgDelete(DevConfigImgDeleteParam imgDeleteParam){
        if(ObjectUtil.isEmpty(imgDeleteParam.getId())){
            return JSONUtil.createObj().set("error", "id不能为空");
//            throw new CommonException("id不能为空");
        }
        DevConfig devConfig = this.queryEntity(imgDeleteParam.getId());
        if(ObjectUtil.isEmpty(devConfig)){
            return JSONUtil.createObj().set("error", "找不到对应的文件，id值为"+imgDeleteParam.getId());
//            throw new CommonException("找不到对应的文件，id值为"+imgDeleteParam.getId());
        }

        List<JSONObject> jsonObjectList = new JSONArray(devConfig.getConfigValue()).toList(JSONObject.class);
        //要被删除的图片
        JSONObject removedObject = new JSONObject();
       for(JSONObject item: jsonObjectList){
           if(item.containsKey(imgDeleteParam.getDevFileId())){
               removedObject = item;
           }
       }
       //删除本地文件
        DevFileIdParam fileIdParam = new DevFileIdParam();
        fileIdParam.setId(imgDeleteParam.getDevFileId());
        List<DevFileIdParam> idList = new ArrayList<DevFileIdParam>();
        idList.add(fileIdParam);
        //是否删除放在本地/服务器的文件？
        fileService.deleteLocal(idList);
        //删除数据库记录
        fileService.delete(idList);

       //删除记录
        jsonObjectList.remove(removedObject);

        devConfig.setConfigValue(jsonObjectList.toString());

        this.updateById(devConfig);

        return JSONUtil.createObj().set("success", "操作成功");
        // 移除对应的缓存
//        commonCacheOperator.remove(CONFIG_CACHE_KEY + tenApi.getCurrentTenDomain() + ":" + devConfig.getConfigKey());

    }
}
