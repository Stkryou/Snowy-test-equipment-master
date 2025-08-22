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
package vip.xiaonuo.biz.modular.flowrlzylzsqb.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollStreamUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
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
import com.fhs.trans.service.impl.TransService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.param.*;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.result.BizFlowRlzyLzsqbExportResult;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.entity.BizFlowRlzyRzsqb;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.param.BizFlowRlzyRzsqbExportParam;
import vip.xiaonuo.biz.modular.flowrlzyrzsqb.result.BizFlowRlzyRzsqbExportResult;
import vip.xiaonuo.common.enums.CommonSortOrderEnum;
import vip.xiaonuo.common.exception.CommonException;
import vip.xiaonuo.common.page.CommonPageRequest;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.entity.BizFlowRlzyLzsqb;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.mapper.BizFlowRlzyLzsqbMapper;
import vip.xiaonuo.biz.modular.flowrlzylzsqb.service.BizFlowRlzyLzsqbService;
import vip.xiaonuo.common.util.CommonDownloadUtil;
import vip.xiaonuo.common.util.CommonResponseUtil;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 工作流-人力资源-离职申请表Service接口实现类
 *
 * @author zhangp
 * @date  2025/06/24 11:30
 **/
@Service
public class BizFlowRlzyLzsqbServiceImpl extends ServiceImpl<BizFlowRlzyLzsqbMapper, BizFlowRlzyLzsqb> implements BizFlowRlzyLzsqbService {

    @Resource
    private TransService transService;


    @Override
    public Page<BizFlowRlzyLzsqb> page(BizFlowRlzyLzsqbPageParam bizFlowRlzyLzsqbPageParam) {
        QueryWrapper<BizFlowRlzyLzsqb> queryWrapper = new QueryWrapper<BizFlowRlzyLzsqb>().checkSqlInjection();
        if(ObjectUtil.isNotEmpty(bizFlowRlzyLzsqbPageParam.getXm())){
            queryWrapper.lambda().like(BizFlowRlzyLzsqb::getXm, bizFlowRlzyLzsqbPageParam.getXm());
        }
        if(ObjectUtil.isNotEmpty(bizFlowRlzyLzsqbPageParam.getGz())) {
            queryWrapper.lambda().like(BizFlowRlzyLzsqb::getGz, bizFlowRlzyLzsqbPageParam.getGz());
        }
        if(ObjectUtil.isAllNotEmpty(bizFlowRlzyLzsqbPageParam.getSortField(), bizFlowRlzyLzsqbPageParam.getSortOrder())) {
            CommonSortOrderEnum.validate(bizFlowRlzyLzsqbPageParam.getSortOrder());
            queryWrapper.orderBy(true, bizFlowRlzyLzsqbPageParam.getSortOrder().equals(CommonSortOrderEnum.ASC.getValue()),
                    StrUtil.toUnderlineCase(bizFlowRlzyLzsqbPageParam.getSortField()));
        } else {
            queryWrapper.lambda().orderByAsc(BizFlowRlzyLzsqb::getId);
        }
        return this.page(CommonPageRequest.defaultPage(), queryWrapper);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void add(BizFlowRlzyLzsqbAddParam bizFlowRlzyLzsqbAddParam) {
        BizFlowRlzyLzsqb bizFlowRlzyLzsqb = BeanUtil.toBean(bizFlowRlzyLzsqbAddParam, BizFlowRlzyLzsqb.class);
        this.save(bizFlowRlzyLzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void edit(BizFlowRlzyLzsqbEditParam bizFlowRlzyLzsqbEditParam) {
        BizFlowRlzyLzsqb bizFlowRlzyLzsqb = this.queryEntity(bizFlowRlzyLzsqbEditParam.getId());
        BeanUtil.copyProperties(bizFlowRlzyLzsqbEditParam, bizFlowRlzyLzsqb);
        this.updateById(bizFlowRlzyLzsqb);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<BizFlowRlzyLzsqbIdParam> bizFlowRlzyLzsqbIdParamList) {
        // 执行删除
        this.removeByIds(CollStreamUtil.toList(bizFlowRlzyLzsqbIdParamList, BizFlowRlzyLzsqbIdParam::getId));
    }

    @Override
    public BizFlowRlzyLzsqb detail(BizFlowRlzyLzsqbIdParam bizFlowRlzyLzsqbIdParam) {
        return this.queryEntity(bizFlowRlzyLzsqbIdParam.getId());
    }

    @Override
    public BizFlowRlzyLzsqb queryEntity(String id) {
        BizFlowRlzyLzsqb bizFlowRlzyLzsqb = this.getById(id);
        if(ObjectUtil.isEmpty(bizFlowRlzyLzsqb)) {
            throw new CommonException("工作流-人力资源-离职申请表不存在，id值为：{}", id);
        }
        return bizFlowRlzyLzsqb;
    }

    /**
     * 离职台账的导出功能
     * @param bizFlowRlzyLzsqbExportParam
     * @param response
     * @throws IOException
     */
    @Override
    public void exportRlzyLzsqb(BizFlowRlzyLzsqbExportParam bizFlowRlzyLzsqbExportParam, HttpServletResponse response) throws IOException {

        File tempFile = null;
        try {

            //组织导出数据的条件
            QueryWrapper<BizFlowRlzyLzsqb> queryWrapper = new QueryWrapper<BizFlowRlzyLzsqb>().checkSqlInjection();
            // 校验数据范围
            if(ObjectUtil.isNotEmpty(bizFlowRlzyLzsqbExportParam.getGz())) {
                queryWrapper.lambda().eq(BizFlowRlzyLzsqb::getGz, bizFlowRlzyLzsqbExportParam.getGz());
            }
            if (ObjectUtil.isNotEmpty(bizFlowRlzyLzsqbExportParam.getXm())){
                queryWrapper.lambda().eq(BizFlowRlzyLzsqb::getXm, bizFlowRlzyLzsqbExportParam.getXm());
            }


            String fileName = "离职申请表信息清单.xlsx";
            //查询离职申请台账数据列表
            List<BizFlowRlzyLzsqb> bizFlowRlzyLzsqbList = this.list(queryWrapper);
            if(ObjectUtil.isEmpty(bizFlowRlzyLzsqbList)) {
                throw new CommonException("无数据可导出");
            }
            transService.transBatch(bizFlowRlzyLzsqbList);
            bizFlowRlzyLzsqbList = CollectionUtil.sort(bizFlowRlzyLzsqbList, Comparator.comparing(BizFlowRlzyLzsqb::getSqtime));
            List<BizFlowRlzyLzsqbExportResult> bizFlowRlzyLzsqbExportResultList = bizFlowRlzyLzsqbList.stream()
                    .map(data -> {
                        BizFlowRlzyLzsqbExportResult bizFlowRlzyLzsqbExportResult = new BizFlowRlzyLzsqbExportResult();
                        BeanUtil.copyProperties(data, bizFlowRlzyLzsqbExportResult);
                        bizFlowRlzyLzsqbExportResult.setSqtime(DateUtil.formatDateTime(data.getSqtime()));
                        bizFlowRlzyLzsqbExportResult.setYjtime(DateUtil.formatDateTime(data.getYjtime()));
                        bizFlowRlzyLzsqbExportResult.setJcsj(DateUtil.formatDateTime(data.getJcsj()));
                        return bizFlowRlzyLzsqbExportResult;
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
            EasyExcel.write(tempFile.getPath(), BizFlowRlzyLzsqbExportResult.class)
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
                    .sheet("离职申请表信息")
                    .doWrite(bizFlowRlzyLzsqbExportResultList);
            CommonDownloadUtil.download(tempFile, response);
        } catch (Exception e) {
            log.error(">>> 离职申请表导出异常：", e);
            CommonResponseUtil.renderError(response, "导出失败");
        } finally {
            FileUtil.del(tempFile);
        }
    }


}
