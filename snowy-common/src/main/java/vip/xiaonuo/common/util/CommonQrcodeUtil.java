package vip.xiaonuo.common.util;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.openjdk.nashorn.api.scripting.URLReader;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;

public class CommonQrcodeUtil {

    /**
     * 将对象生成二维码图片并返回字节数组
     *
     * @param object 需要生成二维码的对象
     * @param width  二维码宽度
     * @param height 二维码高度
     * @return 二维码图片的字节数组
     */
    public static <T> byte[] generateQRCodeImage(T object, int width, int height) throws Exception {
        // 1.将对象序列化为 JSON 字符串
        String jsonString = JSONUtil.toJsonStr(object);

        //可视化图片生成
//        String jsonBase64 = generateSmallImageAsBase64((JSONObject) object, 100, 50);
        // 2. 参数配置
        Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M);
        hints.put(EncodeHintType.MARGIN, 3);
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        // 3.生成二维码图片
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
//        String dataUrl = "data:image/png;base64," + jsonBase64;
        BitMatrix bitMatrix = qrCodeWriter.encode(jsonString, BarcodeFormat.QR_CODE, width, height, hints);

        // 4.转换为不透明RGB图像
        BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        BufferedImage rgbImage = new BufferedImage(
                qrImage.getWidth(),
                qrImage.getHeight(),
                BufferedImage.TYPE_INT_RGB
        );
        Graphics2D g = rgbImage.createGraphics();
        g.drawImage(qrImage, 0, 0, Color.WHITE, null);
        g.dispose();

        // 5.输出PNG
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(rgbImage, "png", baos);
        return baos.toByteArray();

//        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
//        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
//        return outputStream.toByteArray();
    }

    /**
     * 将对象生成二维码并返回 Base64 编码的字符串
     *
     * @param object 需要生成二维码的对象
     * @param width  二维码宽度
     * @param height 二维码高度
     * @return Base64 编码的二维码图片
     */
    public static <T> String generateQRCodeBase64(T object, int width, int height) throws Exception {
        byte[] qrCodeImage = generateQRCodeImage(object, width, height);
        return java.util.Base64.getEncoder().encodeToString(qrCodeImage);
    }

    /**
     * 可视化图片生成
     */
    public static String generateSmallImageAsBase64(JSONObject jsObject, int width, int height) throws Exception {
        // 1. 创建微型图片（示例：纯色背景 + 简单文字）
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = image.createGraphics();

        // 设置背景色（白色）
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        // 绘制简单内容（可选）
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 10));
        g.drawString("ID:123", 5, height - 5);
        drawText(g, "设备Id: " + jsObject.getStr("id"), 5, height - 45, 10, Color.GRAY);
        drawText(g, "设备名称：" + jsObject.getStr("equipmentName"), 5, height - 35, 10, Color.BLACK);       // 产品名称
        drawText(g, "设备编码: " + jsObject.getStr("equipmentNumber"), 5, height - 25, 10, Color.BLUE);
        drawText(g, "设备分类: " + jsObject.getStr("equipmentCategoryName"), 5, height - 15, 10, Color.RED);
        drawText(g, "设备条码: " + jsObject.getStr("equipmentBillCode"), 5, height - 15, 10, Color.RED);
        g.dispose();

        // 8. 添加水印（可选）
        drawText(g, "机密信息 - 未经授权禁止传播", 50, 400, 30, Color.GRAY);

        // 2. 转换为 Base64
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(image, "PNG", baos);
        return Base64.getEncoder().encodeToString(baos.toByteArray());
    }

    private static void drawText(Graphics2D g, String text, int x, int y, int fontSize, Color color) {
        g.setColor(color);
        g.setFont(new Font("微软雅黑", Font.PLAIN, fontSize));
        g.drawString(text, x, y);
    }
}
