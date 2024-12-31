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
package vip.xiaonuo.flw.modular.template.service.impl;

import cn.afterturn.easypoi.word.WordExportUtil;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaFoxUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.flw.modular.process.service.FlwProcessService;
import vip.xiaonuo.flw.modular.task.result.FlwTaskAttachmentResult;
import vip.xiaonuo.flw.modular.task.result.FlwTaskDetailResult;
import vip.xiaonuo.flw.modular.template.entity.FlwTemplatePrint;
import vip.xiaonuo.flw.modular.template.enums.FlwTemplatePrintTypeEnum;
import vip.xiaonuo.flw.modular.template.mapper.FlwTemplatePrintMapper;
import vip.xiaonuo.flw.modular.template.param.*;
import vip.xiaonuo.flw.modular.template.service.FlwTemplatePrintService;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 打印模板Service接口实现类
 *
 * @author xuyuxiang
 * @date 2022/6/15 16:39
 **/
@Service
public class FlwTemplatePrintServiceImpl extends ServiceImpl<FlwTemplatePrintMapper, FlwTemplatePrint> implements FlwTemplatePrintService {

    @Resource
    private FlwProcessService flwProcessService;

    @Override
    public Page<FlwTemplatePrint> page(FlwTemplatePrintPageParam flwTemplatePrintPageParam) {
        QueryWrapper<FlwTemplatePrint> queryWrapper = new QueryWrapper<FlwTemplatePrint>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(flwTemplatePrintPageParam.getCategory())) {
            queryWrapper.lambda().eq(FlwTemplatePrint::getCategory, flwTemplatePrintPageParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(flwTemplatePrintPageParam.getSearchKey())) {
            queryWrapper.lambda().like(FlwTemplatePrint::getName, flwTemplatePrintPageParam.getSearchKey());
        }
        if(ObjectUtil.isAllNotEmpty(flwTemplatePrintPageParam.getSortField(), flwTemplatePrintPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(flwTemplatePrintPageParam.getSortOrder());
            queryWrapper.orderBy(true, flwTemplatePrintPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(flwTemplatePrintPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(FlwTemplatePrint::getSortCode);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Override
    public void add(FlwTemplatePrintAddParam flwTemplatePrintAddParam) {
        FlwTemplatePrint flwTemplatePrint = BeanUtil.toBean(flwTemplatePrintAddParam, FlwTemplatePrint.class);
        flwTemplatePrint.setCode(RandomUtil.randomString(10));
        this.save(flwTemplatePrint);
    }

    @Override
    public void edit(FlwTemplatePrintEditParam flwTemplatePrintEditParam) {
        FlwTemplatePrint flwTemplatePrint = this.queryEntity(flwTemplatePrintEditParam.getId());
        BeanUtil.copyProperties(flwTemplatePrintEditParam, flwTemplatePrint);
        this.updateById(flwTemplatePrint);
    }

    @Override
    public void design(FlwTemplatePrintDesignParam flwTemplatePrintDesignParam) {
        this.update(new LambdaUpdateWrapper<FlwTemplatePrint>().eq(FlwTemplatePrint::getId, flwTemplatePrintDesignParam.getId())
                .set(FlwTemplatePrint::getContent, flwTemplatePrintDesignParam.getContent()));
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<FlwTemplatePrintIdParam> flwTemplatePrintIdParamList) {
        this.removeBatchByIds(CollStreamUtil.toList(flwTemplatePrintIdParamList, FlwTemplatePrintIdParam::getId));
    }

    @Override
    public FlwTemplatePrint detail(FlwTemplatePrintIdParam flwTemplatePrintIdParam) {
        return this.queryEntity(flwTemplatePrintIdParam.getId());
    }

    @Override
    public FlwTemplatePrint queryEntity(String id) {
        FlwTemplatePrint flwTemplatePrint = this.getById(id);
        if(ObjectUtil.isEmpty(flwTemplatePrint)) {
            throw new CommonException("打印模板不存在，id值为：{}", id);
        }
        return flwTemplatePrint;
    }

    @Override
    public List<FlwTemplatePrint> flwTemplatePrintSelector(FlwTemplatePrintSelectorListParam flwTemplatePrintSelectorListParam) {
        LambdaQueryWrapper<FlwTemplatePrint> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        if(ObjectUtil.isNotEmpty(flwTemplatePrintSelectorListParam.getCategory())) {
            lambdaQueryWrapper.eq(FlwTemplatePrint::getCategory, flwTemplatePrintSelectorListParam.getCategory());
        }
        if(ObjectUtil.isNotEmpty(flwTemplatePrintSelectorListParam.getSearchKey())) {
            lambdaQueryWrapper.eq(FlwTemplatePrint::getName, flwTemplatePrintSelectorListParam.getSearchKey());
        }
        return this.list(lambdaQueryWrapper);
    }

    @Override
    public void definePrint(FlwTemplatePrintDefinePrintParam flwTemplatePrintDefinePrintParam, HttpServletResponse response) throws IOException {
        FlwTemplatePrint flwTemplatePrint = this.queryEntity(flwTemplatePrintDefinePrintParam.getId());
        if(!flwTemplatePrint.getType().equals(FlwTemplatePrintTypeEnum.DEFINE.getValue())) {
            throw new CommonException("打印模板非自定义模板，id值为：{}", flwTemplatePrintDefinePrintParam.getId());
        }
        if(ObjectUtil.isEmpty(flwTemplatePrint.getContent())) {
            throw new CommonException("打印模板无内容，id值为：{}", flwTemplatePrintDefinePrintParam.getId());
        }
        File destTemplateFile = null;
        File resultFile = null;
        try {
            // 获取打印模板文件url
            String templateFileUrl = flwTemplatePrint.getContent();
            // 获取token名称
            String tokenName = StpUtil.getTokenName();
            // 获取token值
            String tokenValue = StpUtil.getTokenValue();
            // 拼接文件下载地址
            String fileResultUrl = SaFoxUtil.joinParam(templateFileUrl, tokenName, tokenValue);
            // 下载文件
            destTemplateFile = HttpUtil.downloadFileFromUrl(fileResultUrl, FileUtil.file(FileUtil.getTmpDir() +
                    File.separator + "userExportTemplate.docx"));
            // 构造填充的参数
            Map<String, Object> map = JSONUtil.parseObj(flwTemplatePrintDefinePrintParam.getPrintData());
            // 追加审批记录，可将审批记录打印
            List<FlwTaskDetailResult.FlwProcessComment> commentList = flwProcessService
                    .getCommentList(flwTemplatePrintDefinePrintParam.getProcessInstanceId());
            List<JSONObject> jsonObjectList = CollectionUtil.newArrayList();
            for (int i = 0; i < commentList.size(); i++) {
                FlwTaskDetailResult.FlwProcessComment flwProcessComment = commentList.get(i);
                JSONObject jsonObject = JSONUtil.parseObj(flwProcessComment);
                jsonObject.set("index", i+1);
                String attachments = StrUtil.join(StrUtil.COMMA, flwProcessComment.getAttachmentList().stream()
                        .map(FlwTaskAttachmentResult::getAttachmentName).collect(Collectors.toList()));
                jsonObject.set("attachments", attachments);
                jsonObjectList.add(jsonObject);
            }
            map.put("commentList", jsonObjectList);
            // 生成doc
            XWPFDocument doc = WordExportUtil.exportWord07(destTemplateFile.getAbsolutePath(), map);
            // 生成临时导出文件
            resultFile = FileUtil.file(FileUtil.getTmpDir() + File.separator + "打印结果.docx");
            // 写入
            BufferedOutputStream outputStream = FileUtil.getOutputStream(resultFile);
            doc.write(outputStream);
            outputStream.close();
            // 下载
            CommonDownloadUtil.download(resultFile, response);
        } catch (Exception e) {
            log.error(">>> 打印失败：", e);
            CommonResponseUtil.renderError(response, "打印失败");
        } finally {
            // 删除临时文件
            if(ObjectUtil.isNotEmpty(destTemplateFile)) {
                FileUtil.del(destTemplateFile);
            }
            if(ObjectUtil.isNotEmpty(resultFile)) {
                FileUtil.del(resultFile);
            }
        }
    }
}
