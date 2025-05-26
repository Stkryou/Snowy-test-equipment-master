package vip.xiaonuo.common.util;

import cn.hutool.json.JSONObject;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;

public class CommonExcelUtil<T> {
    /**
     * 导出数据到 Excel 文件
     *
     * @param dataList   数据列表
     * @param fileName    文件名
     * @Param response 响应流
     */
    public void exportToExcel(List<T> dataList, String fileName,
                    HttpServletResponse response, List<FieldHandler<T>> fieldHandlers) throws IOException {

        // 创建 Excel 工作簿
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            //设置响应头
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream;charset=UTF-8");
            // 创建表头
            Row headerRow = sheet.createRow(0);
            headerRow.createCell(0).setCellValue("序号"); // 第一列为序号
            for (int i = 0; i < fieldHandlers.size(); i++) {
                Cell cell = headerRow.createCell(i + 1);
                cell.setCellValue(fieldHandlers.get(i).getFieldName());
            }

            // 填充数据
            int rowNum = 1; // 数据行从第2行开始
            int serialNumber = 1; // 序号从1开始
            for (T data : dataList) {
                Row row = sheet.createRow(rowNum++);
                // 第一列写入序号
                row.createCell(0).setCellValue(serialNumber++);
                // 后续列写入字段数据
                for (int j = 0; j < fieldHandlers.size(); j++) {
                    Cell cell = row.createCell(j + 1); // 从第2列开始
                    Object value = fieldHandlers.get(j).getValueExtractor().apply(data);
                    cell.setCellValue(value == null ? "" : value.toString());
                }
            }

             //写入响应流
            workbook.write(response.getOutputStream());
        }catch (IOException e){
            e.printStackTrace();
            if (!response.isCommitted()) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                try {
                    response.getWriter().write("导出失败：" + e.getMessage());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    public void exportToExcelWithHeader(List<T> dataList, String fileName,
                                        HttpServletResponse response, List<FieldHandler<T>> fieldHandlers, List<JSONObject> headerList) throws IOException {

        // 创建 Excel 工作簿
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            //设置响应头
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream;charset=UTF-8");

            // 创建固定信息行（第一行）
            Row infoRow = sheet.createRow(0);
            // 合并第一行的列
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, fieldHandlers.size())); // 合并第1行第1-10列
            // 调整行高以适应内容
            int hight = (int)headerList.size();
            hight = hight >= 1 ? hight : 1;
            infoRow.setHeightInPoints((hight * sheet.getDefaultRowHeightInPoints()));
            //写入表头
            int index = 0;
            StringBuilder sb = new StringBuilder();
            for(JSONObject header : headerList){
                if(index > 0) sb.append("\n"); // 每个条目换行
                sb.append(header.getStr("key")).append(": ").append(header.getStr("value"));
                index++;
            }
            // 设置单元格样式 - 允许换行 + 黄色/蓝色背景
            CellStyle yellowRowStyle = workbook.createCellStyle();
            yellowRowStyle.setWrapText(true); // 允许换行
            yellowRowStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex()); // 蓝色背景
            yellowRowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle blueRowStyle = workbook.createCellStyle();
            blueRowStyle.setFillForegroundColor(IndexedColors.BLUE.getIndex()); // 蓝色背景
            blueRowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            //创建合并单元格
            Cell mergedCell = infoRow.createCell(0);
            mergedCell.setCellValue(sb.toString());
            mergedCell.setCellStyle(yellowRowStyle);

            // 创建表头
            Row headerRow = sheet.createRow(1);
            Cell headerCell = headerRow.createCell(0);//第一列为序号
            headerCell.setCellValue("序号");
            headerCell.setCellStyle(blueRowStyle);
//            headerRow.createCell(0).setCellValue("序号"); // 第一列为序号
            for (int i = 0; i < fieldHandlers.size(); i++) {
                Cell cell = headerRow.createCell(i + 1);
                cell.setCellValue(fieldHandlers.get(i).getFieldName());
                cell.setCellStyle(blueRowStyle);
            }


            // 填充数据
            int rowNum = 2; // 数据行从第2行开始
            int serialNumber = 1; // 序号从1开始
            for (T data : dataList) {
                Row row = sheet.createRow(rowNum++);
                // 第一列写入序号
                row.createCell(0).setCellValue(serialNumber++);
                // 后续列写入字段数据
                for (int j = 0; j < fieldHandlers.size(); j++) {
                    Cell cell = row.createCell(j + 1); // 从第2列开始
                    Object value = fieldHandlers.get(j).getValueExtractor().apply(data);
                    cell.setCellValue(value == null ? "" : value.toString());
                }
            }

            //写入响应流
            workbook.write(response.getOutputStream());
        }catch (IOException e){
            e.printStackTrace();
            if (!response.isCommitted()) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                try {
                    response.getWriter().write("导出失败：" + e.getMessage());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    public void exportToExcel(List<T> dataList, String fileName,
                              HttpServletResponse response, String[] includeFields) throws IOException {

        // 创建 Excel 工作簿
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Sheet1");

            //设置响应头
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
            response.setHeader("Access-Control-Allow-Origin", "*");
            response.setHeader("Access-Control-Expose-Headers", "Content-Disposition");
            response.setContentType("application/octet-stream;charset=UTF-8");
            // 创建表头
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < includeFields.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(includeFields[i]);
            }

            // 填充数据
            for (int i = 0; i < dataList.size(); i++) {
                T data = dataList.get(i);
                Row row = sheet.createRow(i + 1);

                for (int j = 0; j < includeFields.length; j++) {
                    Cell cell = row.createCell(j);
                    Object value = getFieldValue(data, includeFields[j]);
                    cell.setCellValue(value == null ? "" : value.toString());
                }
            }

            //写入响应流
            workbook.write(response.getOutputStream());
        }catch (IOException e){
            e.printStackTrace();
            if (!response.isCommitted()) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                try {
                    response.getWriter().write("导出失败：" + e.getMessage());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    /**
     * 通过反射获取字段值
     *
     * @param data      实体对象
     * @param fieldName 字段名
     * @return 字段值
     */
    private static <T> Object getFieldValue(T data, String fieldName) {
        try {
            Field field = data.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            return field.get(data);
        } catch (Exception e) {
            throw new RuntimeException("Failed to get field value: " + fieldName, e);
        }
    }
}
/**
    ExcelUtil导出表工具的用法

 //       try {
 //            //定义导出的字段(包含实体字段与临时字段)-表头
 //            List<FieldHandler<?>> fieldHandlers = Arrays.asList(
 //                    new FieldHandler<>("编号", bizFile -> ((BizFile) bizFile).getId()),
 //                    new FieldHandler<>("租户号", BizFile::getTenantId)
 //            );
 //            CommonExcelUtil excelUtil = new CommonExcelUtil();
 //            excelUtil.exportToExcel(this.list(queryWrapper), "test", response, fieldHandlers);
 //        }catch(Exception e){
 //            e.printStackTrace();
 //            if (!response.isCommitted()) {
 //                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
 //            }
 //        }
 */

