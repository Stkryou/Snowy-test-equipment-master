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
package vip.xiaonuo.biz.modular.flowrlzyrzsqb.service.impl;

import cn.afterturn.easypoi.entity.ImageEntity;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.write.handler.CellWriteHandler;
import com.alibaba.excel.write.handler.context.CellWriteHandlerContext;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.excel.write.style.row.AbstractRowHeightStyleStrategy;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fhs.core.trans.vo.VO;
import com.fhs.trans.service.impl.TransService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.auth.core.util.StpLoginUserUtil;
import vip.xiaonuo.biz.core.enums.BizBuildInEnum;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.*;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.result.BizFlowRlzyRzsqbExportResult;
import vip.xiaonuo.biz.modular.user.entity.BizUser;
import vip.xiaonuo.biz.modular.user.enums.BizUserStatusEnum;
import vip.xiaonuo.biz.modular.user.result.BizUserExportResult;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.excel.CommonExcelCustomMergeStrategy;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity.BizFlowRlzyRzsqb;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.mapper.BizFlowRlzyRzsqbMapper;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.service.BizFlowRlzyRzsqbService;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;
import vip.xiaonuo.sys.api.SysOrgApi;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 工作流-人力资源-入职申请表Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/24 11:27
 **/
@Service
public class BizFlowRlzyRzsqbServiceImpl extends ServiceImpl<BizFlowRlzyRzsqbMapper, BizFlowRlzyRzsqb> implements BizFlowRlzyRzsqbService {


    @Autowired
    private SysOrgApi sysOrgApi;

    @Resource
    private TransService transService;

    @Override
    public Page<BizFlowRlzyRzsqb> page(BizFlowRlzyRzsqbPageParam bizFlowRlzyRzsqbPageParam) {
        QueryWrapper<BizFlowRlzyRzsqb> queryWrapper = new QueryWrapper<BizFlowRlzyRzsqb>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizFlowRlzyRzsqbPageParam.getGz())) {
            queryWrapper.lambda().like(BizFlowRlzyRzsqb::getGz, bizFlowRlzyRzsqbPageParam.getGz());
        }
        if(ObjectUtil.isNotEmpty(bizFlowRlzyRzsqbPageParam.getXm())) {
            queryWrapper.lambda().like(BizFlowRlzyRzsqb::getXm, bizFlowRlzyRzsqbPageParam.getXm());
        }
        if(ObjectUtil.isAllNotEmpty(bizFlowRlzyRzsqbPageParam.getSortField(), bizFlowRlzyRzsqbPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFlowRlzyRzsqbPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFlowRlzyRzsqbPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFlowRlzyRzsqbPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFlowRlzyRzsqb::getId);
        }
        Page<BizFlowRlzyRzsqb> page =  this.page(CommonPageRequest.defaultPage(), queryWrapper);
        try{
            // 1. 直接收集 bm -> record 的映射，方便后续处理
            Map<String, BizFlowRlzyRzsqb> recordMap = page.getRecords().stream()
                    .collect(Collectors.toMap(
                            record -> Objects.toString(record.getBm(), "").replaceAll("\\D", ""), // userId
                            record -> record,
                            (existing, replacement) -> existing // 有重复key时保留第一个
                    ));

            // 2. 查询机构列表
            List<JSONObject> orgList = sysOrgApi.orgListByIdList(new ArrayList<>(recordMap.keySet()));

            // 3. 直接赋值
            orgList.forEach(user -> {
                String orgId = user.getStr("id");
                String name = user.getStr("name");
                BizFlowRlzyRzsqb record = recordMap.get(orgId);
                if (record != null) {
                    record.setBm(name);
                }else{
                    record.setBm("");
                }
            });
        }catch (Exception e){
            e.printStackTrace();
            throw new CommonException("查询失败");
        }
        return page;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFlowRlzyRzsqbAddParam bizFlowRlzyRzsqbAddParam) {
        BizFlowRlzyRzsqb bizFlowRlzyRzsqb = BeanUtil.toBean(bizFlowRlzyRzsqbAddParam, BizFlowRlzyRzsqb.class);
        this.save(bizFlowRlzyRzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFlowRlzyRzsqbEditParam bizFlowRlzyRzsqbEditParam) {
        BizFlowRlzyRzsqb bizFlowRlzyRzsqb = this.queryEntity(bizFlowRlzyRzsqbEditParam.getId());
        BeanUtil.copyProperties(bizFlowRlzyRzsqbEditParam, bizFlowRlzyRzsqb);
        this.updateById(bizFlowRlzyRzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFlowRlzyRzsqbIdParam> bizFlowRlzyRzsqbIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFlowRlzyRzsqbIdParamList, BizFlowRlzyRzsqbIdParam::getId));
    }

    @Override
    public BizFlowRlzyRzsqb detail(BizFlowRlzyRzsqbIdParam bizFlowRlzyRzsqbIdParam) {
        return this.queryEntity(bizFlowRlzyRzsqbIdParam.getId());
    }

    @Override
    public BizFlowRlzyRzsqb queryEntity(String id) {
        BizFlowRlzyRzsqb bizFlowRlzyRzsqb = this.getById(id);
        if(ObjectUtil.isEmpty(bizFlowRlzyRzsqb)) {
            throw new CommonException("工作流-人力资源-入职申请表不存在，id值为：{}", id);
        }
        return bizFlowRlzyRzsqb;
    }

    @Override
    public void exportRlzyRzsqb(BizFlowRlzyRzsqbExportParam bizFlowRlzyRzsqbExportParam, HttpServletResponse response) throws IOException {
        File tempFile = null;
        try {
            QueryWrapper<BizFlowRlzyRzsqb> queryWrapper = new QueryWrapper<BizFlowRlzyRzsqb>().checkSqlInjection();
            // 校验数据范围
            if(ObjectUtil.isNotEmpty(bizFlowRlzyRzsqbExportParam.getGz())) {
                queryWrapper.lambda().eq(BizFlowRlzyRzsqb::getGz, bizFlowRlzyRzsqbExportParam.getGz());
            }
            if (ObjectUtil.isNotEmpty(bizFlowRlzyRzsqbExportParam.getXm())){
                queryWrapper.lambda().eq(BizFlowRlzyRzsqb::getXm, bizFlowRlzyRzsqbExportParam.getXm());
            }
            String fileName = "入职申请表信息清单.xlsx";
            List<BizFlowRlzyRzsqb> bizFlowRlzyRzsqbList = this.list(queryWrapper);
            if(ObjectUtil.isEmpty(bizFlowRlzyRzsqbList)) {
                throw new CommonException("无数据可导出");
            }
            transService.transBatch(bizFlowRlzyRzsqbList);
            bizFlowRlzyRzsqbList = CollectionUtil.sort(bizFlowRlzyRzsqbList, Comparator.comparing(BizFlowRlzyRzsqb::getRztime));
            List<BizFlowRlzyRzsqbExportResult> bizFlowRlzyRzsqbExportResultList = bizFlowRlzyRzsqbList.stream()
                    .map(bizFlowRlzyRzsqb -> {
                        BizFlowRlzyRzsqbExportResult bizFlowRlzyRzsqbExportResult = new BizFlowRlzyRzsqbExportResult();
                        BeanUtil.copyProperties(bizFlowRlzyRzsqb, bizFlowRlzyRzsqbExportResult);
                        // 入职时间处理
                        bizFlowRlzyRzsqbExportResult.setCsrq(DateUtil.formatDateTime(bizFlowRlzyRzsqb.getCsrq()));
                        // 出生时间处理
                        bizFlowRlzyRzsqbExportResult.setRztime(DateUtil.formatDateTime(bizFlowRlzyRzsqb.getRztime()));

                        // 身份证正面处理
                        if (StrUtil.isEmpty(bizFlowRlzyRzsqb.getSfzz()) || bizFlowRlzyRzsqb.getSfzz().length() < 5){
                            bizFlowRlzyRzsqbExportResult.setSfzz("");
                        }else{
                            String sfzzStr =  bizFlowRlzyRzsqb.getSfzz().replace("[\"", "").replace("\"]", "");
                            bizFlowRlzyRzsqbExportResult.setSfzz(sfzzStr);
                        }

                        // 身份证反面处理
                        if (StrUtil.isEmpty(bizFlowRlzyRzsqb.getSfzf()) || bizFlowRlzyRzsqb.getSfzf().length() < 5){
                            bizFlowRlzyRzsqbExportResult.setSfzf("");
                        }else{
                            String sfzfStr =  bizFlowRlzyRzsqb.getSfzz().replace("[\"", "").replace("\"]", "");
                            bizFlowRlzyRzsqbExportResult.setSfzf(sfzfStr);
                        }

                        // 体检报告处理
                        if (StrUtil.isEmpty(bizFlowRlzyRzsqb.getTjbg()) || bizFlowRlzyRzsqb.getTjbg().length() < 5){
                            bizFlowRlzyRzsqbExportResult.setTjbg("");
                        }else{
                            String tjbgStr =  bizFlowRlzyRzsqb.getTjbg().replace("[\"", "").replace("\"]", "");
                            bizFlowRlzyRzsqbExportResult.setTjbg(tjbgStr);
                        }

                        return bizFlowRlzyRzsqbExportResult;
                    }).collect(Collectors.toList());
            // 创建临时文件
            tempFile = FileUtil.file(FileUtil.getTmpDir() + FileUtil.FILE_SEPARATOR + fileName);

            // 头的策略
            WriteCellStyle headWriteCellStyle = new WriteCellStyle();
            WriteFont headWriteFont = new WriteFont();
            headWriteFont.setFontHeightInPoints((short) 14);
            headWriteCellStyle.setWriteFont(headWriteFont);
            // 水平垂直居中
            headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
            headWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 内容的策略
            WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
            // 这里需要指定 FillPatternType 为FillPatternType.SOLID_FOREGROUND 不然无法显示背景颜色.头默认了 FillPatternType所以可以不指定
            contentWriteCellStyle.setFillPatternType(FillPatternType.SOLID_FOREGROUND);
            // 内容背景白色
            contentWriteCellStyle.setFillForegroundColor(IndexedColors.WHITE.getIndex());
            WriteFont contentWriteFont = new WriteFont();

            // 内容字体大小
            contentWriteFont.setFontHeightInPoints((short) 12);
            contentWriteCellStyle.setWriteFont(contentWriteFont);

            //设置边框样式，细实线
            contentWriteCellStyle.setBorderLeft(BorderStyle.THIN);
            contentWriteCellStyle.setBorderTop(BorderStyle.THIN);
            contentWriteCellStyle.setBorderRight(BorderStyle.THIN);
            contentWriteCellStyle.setBorderBottom(BorderStyle.THIN);

            // 水平垂直居中
            contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
            contentWriteCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // 这个策略是 头是头的样式 内容是内容的样式 其他的策略可以自己实现
            HorizontalCellStyleStrategy horizontalCellStyleStrategy = new HorizontalCellStyleStrategy(headWriteCellStyle,
                    contentWriteCellStyle);

            // 写excel
            EasyExcel.write(tempFile.getPath(), BizFlowRlzyRzsqbExportResult.class)
                    // 自定义样式
                    .registerWriteHandler(horizontalCellStyleStrategy)
                    // 自动列宽
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                    // 机构分组合并单元格
//                    .registerWriteHandler(new CommonExcelCustomMergeStrategy(bizFlowRlzyRzsqbList.stream().map()
//                            .collect(Collectors.toList()), 0))
                    // 设置第一行字体
                    .registerWriteHandler(new CellWriteHandler() {
                        @Override
                        public void afterCellDispose(CellWriteHandlerContext context) {
                            WriteCellData<?> cellData = context.getFirstCellData();
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            Integer rowIndex = context.getRowIndex();
                            if(rowIndex == 0) {
                                WriteFont headWriteFont = new WriteFont();
                                headWriteFont.setFontName("宋体");
                                headWriteFont.setBold(true);
                                headWriteFont.setFontHeightInPoints((short) 16);
                                writeCellStyle.setWriteFont(headWriteFont);
                            }
                        }
                    })
                    // 设置表头行高
                    .registerWriteHandler(new AbstractRowHeightStyleStrategy() {
                        @Override
                        protected void setHeadColumnHeight(Row row, int relativeRowIndex) {
                            if(relativeRowIndex == 0) {
                                // 表头第一行
                                row.setHeightInPoints(34);
                            } else {
                                // 表头其他行
                                row.setHeightInPoints(30);
                            }
                        }
                        @Override
                        protected void setContentColumnHeight(Row row, int relativeRowIndex) {
                            // 内容行
                            row.setHeightInPoints(20);
                        }
                    })
                    .sheet("入职申请表信息")
                    .doWrite(bizFlowRlzyRzsqbExportResultList);
            CommonDownloadUtil.download(tempFile, response);
        } catch (Exception e) {
            log.error(">>> 入职申请表导出异常：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        } finally {
            FileUtil.del(tempFile);
        }
    }

}
