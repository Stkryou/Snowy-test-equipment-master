package vip.xiaonuo.common.util;

import com.itextpdf.html2pdf.ConverterProperties;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.html2pdf.resolver.font.DefaultFontProvider;
import com.itextpdf.layout.font.FontProvider;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class CommonPdfExport {
    private static final TemplateEngine templateEngine;

    static {
        // 初始化模板引擎
        ClassLoaderTemplateResolver templateResolver = new ClassLoaderTemplateResolver();
        templateResolver.setPrefix("templates/pdf/"); // 模板存放路径
        templateResolver.setSuffix(".html"); // 模板后缀
        templateResolver.setTemplateMode(TemplateMode.HTML);
        templateResolver.setCharacterEncoding(StandardCharsets.UTF_8.name());

        templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(templateResolver);
    }

    /**
     * 通用PDF生成方法
     * @param templateName 模板名称
     * @param data 数据对象(可以是Map或POJO)
     * @return PDF字节数组
     */
    public static byte[] generatePdf(String templateName, Object data) throws IOException {
        Context context = new Context();

        // 根据数据类型设置变量
        if (data instanceof Map) {
            context.setVariables((Map<String, Object>) data);
        } else {
            context.setVariable("data", data); // 默认变量名为"data"
        }

        // 渲染HTML模板
        String htmlContent = templateEngine.process(templateName, context);
        System.out.println("生成的HTML内容：\n" + htmlContent);  // 检查变量是否被替换
        // 转换为PDF
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            // 在调用HtmlConverter时指定中文字体
            ConverterProperties properties = new ConverterProperties();
            FontProvider fontProvider = new DefaultFontProvider(false, false, false);
            fontProvider.addFont("fonts/NotoSerifCJKsc-Regular.ttf"); // 指定字体文件路径
            properties.setFontProvider(fontProvider);
            //强制单页输出
            properties.setCreateAcroForm(false);
            HtmlConverter.convertToPdf(htmlContent, outputStream, properties);
            return outputStream.toByteArray();
        }
    }

    /**
     * 生成检验报告PDF(使用Map数据)
     * @param reportData 检验报告数据(Map格式)
     * @return PDF字节数组
     */
    public static byte[] generateInspectionReport(String templateName, Map<String, Object> reportData) throws IOException {
        return generatePdf(templateName, reportData);
    }
}
