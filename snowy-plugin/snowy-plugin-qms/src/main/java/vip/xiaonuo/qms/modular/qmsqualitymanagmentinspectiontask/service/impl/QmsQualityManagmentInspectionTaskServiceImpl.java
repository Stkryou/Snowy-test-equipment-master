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
package vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fhs.common.utils.JsonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.pojo.CommonResult;
import vip.xiaonuo.dev.api.DevFileApi;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.entity.QmsQualityManagmentInspectionItem;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.param.QmsQualityManagmentInspectionItemAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionitem.service.QmsQualityManagmentInspectionItemService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.entity.QmsQualityManagmentInspectionProductOrder;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectionproductorder.service.QmsQualityManagmentInspectionProductOrderService;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.constants.QmsQualityManagmentInspectionConstants;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.entity.QmsQualityManagmentInspectionTask;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.mapper.QmsQualityManagmentInspectionTaskMapper;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskAddParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskEditParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskIdParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.param.QmsQualityManagmentInspectionTaskPageParam;
import vip.xiaonuo.qms.modular.qmsqualitymanagmentinspectiontask.service.QmsQualityManagmentInspectionTaskService;
import cn.hutool.core.codec.Base64;
import cn.hutool.core.io.FileUtil;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.apache.tomcat.util.codec.binary.Base64.decodeBase64;

/**
 * 质量管理_任务执行_模块管理Service接口实现类
 *
 * @author zhangp
 * @date  2025/03/26 14:51
 **/
@Service
public class QmsQualityManagmentInspectionTaskServiceImpl extends ServiceImpl<QmsQualityManagmentInspectionTaskMapper, QmsQualityManagmentInspectionTask> implements QmsQualityManagmentInspectionTaskService {

    @Autowired
    public QmsQualityManagmentInspectionItemService qmsQualityManagmentInspectionItemService;

    @Autowired
    public QmsQualityManagmentInspectionProductOrderService qmsQualityManagmentInspectionProductOrderService;

    @Autowired
    private DevFileApi devFileApi;

    @Value("${thumbnail.width:200}")
    private int thumbnailWidth;

    @Value("${thumbnail.height:200}")
    private int thumbnailHeight;

    /**
     * 生成缩略图
     * @param base64Image 原始图片的base64字符串
     * @return 缩略图的base64字符串
     */
    private String generateThumbnail(String base64Image) {
        if (StrUtil.isBlank(base64Image)) {
            return null;
        }
        try {
            // 解码base64图片
            byte[] imageBytes = Base64.decode(base64Image);
            ByteArrayInputStream bis = new ByteArrayInputStream(imageBytes);
            BufferedImage originalImage = ImageIO.read(bis);
            
            // 计算缩略图尺寸
            int originalWidth = originalImage.getWidth();
            int originalHeight = originalImage.getHeight();
            double ratio = Math.min(
                (double) thumbnailWidth / originalWidth,
                (double) thumbnailHeight / originalHeight
            );
            int newWidth = (int) (originalWidth * ratio);
            int newHeight = (int) (originalHeight * ratio);
            
            // 创建缩略图
            BufferedImage thumbnail = new BufferedImage(newWidth, newHeight, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = thumbnail.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g.drawImage(originalImage, 0, 0, newWidth, newHeight, null);
            g.dispose();
            
            // 转换为base64
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ImageIO.write(thumbnail, "JPEG", bos);
            return Base64.encode(bos.toByteArray());
        } catch (Exception e) {
            log.error("生成缩略图失败", e);
            return null;
        }
    }

    @Override
    public Page<QmsQualityManagmentInspectionTask> page(QmsQualityManagmentInspectionTaskPageParam qmsQualityManagmentInspectionTaskPageParam) {
        QueryWrapper<QmsQualityManagmentInspectionTask> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionTask>().checkSqlInjection();
        // 排除imageUpload字段，只查询缩略图
        queryWrapper.select(QmsQualityManagmentInspectionTask.class, info -> 
            !info.getColumn().equals("image_upload"));
        
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProcessOrderId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getProcessOrderId, qmsQualityManagmentInspectionTaskPageParam.getProcessOrderId());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProductName())) {
            queryWrapper.lambda().like(QmsQualityManagmentInspectionTask::getProductName, qmsQualityManagmentInspectionTaskPageParam.getProductName());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getModelId())) {
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getModelId, qmsQualityManagmentInspectionTaskPageParam.getModelId());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getActionId())){
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getActionId, qmsQualityManagmentInspectionTaskPageParam.getActionId());
        }
        if(ObjectUtil.isNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getProcessName())){
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getProcessName, qmsQualityManagmentInspectionTaskPageParam.getProcessName());
        }
        if(ObjectUtil.isAllNotEmpty(qmsQualityManagmentInspectionTaskPageParam.getSortField(), qmsQualityManagmentInspectionTaskPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(qmsQualityManagmentInspectionTaskPageParam.getSortOrder());
            queryWrapper.orderBy(true, qmsQualityManagmentInspectionTaskPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(qmsQualityManagmentInspectionTaskPageParam.getSortField()));
        }
        else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionTask::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(QmsQualityManagmentInspectionTaskAddParam qmsQualityManagmentInspectionTaskAddParam) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = BeanUtil.toBean(qmsQualityManagmentInspectionTaskAddParam, QmsQualityManagmentInspectionTask.class);
        this.save(qmsQualityManagmentInspectionTask);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(List<QmsQualityManagmentInspectionTaskEditParam> editParamList) {
        for(QmsQualityManagmentInspectionTaskEditParam task: editParamList){
            QmsQualityManagmentInspectionTask inspectionTask = this.queryEntity(task.getId());

            String oldImage = inspectionTask.getThumbnailImage();
            BeanUtil.copyProperties(task, inspectionTask);
            
            // 如果图片发生变化，生成新的缩略图
            if (ObjectUtil.isNotEmpty(task.getImageUpload())){
                if(StrUtil.isBlank(oldImage)) {
                    byte[] imageBytes = Base64.decode(task.getImageUpload());
                    MultipartFile multipartFile = new MockMultipartFile(
                            "file",                        // 参数名
                            "image.png",                   // 文件名
                            "image/png",                  // ContentType
                            imageBytes                     // 文件内容
                    );
                    String url = devFileApi.storageFIleWithReturnUrlPreview(multipartFile);
                    inspectionTask.setThumbnailImage(url);
//                    inspectionTask.setThumbnailImage(generateThumbnail(task.getImageUpload()));
                }
            }
            
                this.updateById(inspectionTask);
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<QmsQualityManagmentInspectionTaskIdParam> qmsQualityManagmentInspectionTaskIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(qmsQualityManagmentInspectionTaskIdParamList, QmsQualityManagmentInspectionTaskIdParam::getId));
    }

    @Override
    public QmsQualityManagmentInspectionTask detail(QmsQualityManagmentInspectionTaskIdParam qmsQualityManagmentInspectionTaskIdParam) {
        return this.queryEntity(qmsQualityManagmentInspectionTaskIdParam.getId());
    }

    @Override
    public QmsQualityManagmentInspectionTask queryEntity(String id) {
        QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = this.getById(id);
        if(ObjectUtil.isEmpty(qmsQualityManagmentInspectionTask)) {
            throw new CommonException("质量管理_任务执行_模块管理不存在，id值为：{}", id);
        }
        return qmsQualityManagmentInspectionTask;
    }

    @Override
    public void generateTask(List<QmsQualityManagmentInspectionItem> qmsItemList, QmsQualityManagmentInspectionProductOrder product, String checkType, String actionId) {

        //生成质检任务
        try{
            //遍历item,生成执行任务
            qmsItemList.forEach(item -> {
                QmsQualityManagmentInspectionTask qmsQualityManagmentInspectionTask = new QmsQualityManagmentInspectionTask();

                //模板ID
                qmsQualityManagmentInspectionTask.setModelId(product.getModelId());
                //生产工单ID
                qmsQualityManagmentInspectionTask.setProcessOrderId(product.getTaskCode());
                //质检清单ID
                qmsQualityManagmentInspectionTask.setActionId(actionId);
                //产品名称
                qmsQualityManagmentInspectionTask.setProductName(product.getProductName());
                //产品规格
                qmsQualityManagmentInspectionTask.setProductSpecification(product.getProductSpecification());
                //产品编码
                qmsQualityManagmentInspectionTask.setProductNumber(product.getProductNumber());

                //工序名称
                qmsQualityManagmentInspectionTask.setProcessName(item.getProcessName());
                //质检计划名称
                qmsQualityManagmentInspectionTask.setInspectionName(item.getInspectionName());
                //质检项目名称
                qmsQualityManagmentInspectionTask.setProjectName(item.getProjectName());
                //上控制限
                qmsQualityManagmentInspectionTask.setLimitUp(item.getLimitUp());
                //下控制限
                qmsQualityManagmentInspectionTask.setLimitDown(item.getLimitDown());
                //单位
                qmsQualityManagmentInspectionTask.setAbbreviation(item.getAbbreviation());
                //判定结果
                qmsQualityManagmentInspectionTask.setJudgmentResult(item.getJudgmentResult());
                //图片是否上传
                qmsQualityManagmentInspectionTask.setIsImageUpload(item.getIsImageUpload());
                //检测工具
                qmsQualityManagmentInspectionTask.setCheckTool(item.getCheckTool());
                //显示SPC
                qmsQualityManagmentInspectionTask.setShowSpc(item.getShowSpc());
                //质检结果
//                qmsQualityManagmentInspectionTask.setQualityCheckResult("合格");

                //首检-质检类型
                if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_FIRST)){
                    qmsQualityManagmentInspectionTask.setQualityCheckTypeFirst((checkType));
//                    qmsQualityManagmentInspectionTask.setIsRequiredFirst(params.getStr("isRequired"));
//                    qmsQualityManagmentInspectionTask.setSampleQuanityFirst(params.getStr("sampleQuanity"));
//                    qmsQualityManagmentInspectionTask.setTriggerTypeFirst(params.getStr("triggerType"));
//                    qmsQualityManagmentInspectionTask.setIntervalTimeFirst(params.getStr("intervalTime"));
                }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_PATROL)){
                    qmsQualityManagmentInspectionTask.setQualityCheckTypePatrol((checkType));
                }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_SELF)){
                    qmsQualityManagmentInspectionTask.setQualityCheckTypeSelf((checkType));
                }else if(checkType.equals(QmsQualityManagmentInspectionConstants.CHECK_TYPE_FINAL)) {
                    qmsQualityManagmentInspectionTask.setQualityCheckTypeFinal((checkType));
                }
              this.saveOrUpdate(qmsQualityManagmentInspectionTask);
            });
        }catch (Exception e){
            e.printStackTrace();
            throw new CommonException("质检任务明细生成失败");
        }
    }

    public CommonResult<String> qmsTaskbuild(String checkType){


        return CommonResult.ok("质检任务生成成功");
    }

    @Override
    public List<String> getAllProcessName(QmsQualityManagmentInspectionTaskPageParam pageParam){
        QueryWrapper<QmsQualityManagmentInspectionTask> queryWrapper = new QueryWrapper<QmsQualityManagmentInspectionTask>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(pageParam.getActionId())){
            queryWrapper.lambda().eq(QmsQualityManagmentInspectionTask::getActionId, pageParam.getActionId());
        }
        if(ObjectUtil.isAllNotEmpty(pageParam.getSortField(), pageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(pageParam.getSortOrder());
            queryWrapper.orderBy(true, pageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(pageParam.getSortField()));
        }
        else {
            queryWrapper.lambda().orderByAsc(QmsQualityManagmentInspectionTask::getId);
        }

        List<QmsQualityManagmentInspectionTask> taskList = this.list(queryWrapper);

        return taskList.stream().map(QmsQualityManagmentInspectionTask::getProcessName).distinct().collect(Collectors.toList());
    }
}
