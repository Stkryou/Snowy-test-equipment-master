package vip.xiaonuo.common.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class CommonQrcodeUtil {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 将对象生成二维码图片并返回字节数组
     *
     * @param object 需要生成二维码的对象
     * @param width  二维码宽度
     * @param height 二维码高度
     * @return 二维码图片的字节数组
     */
    public static <T> byte[] generateQRCodeImage(T object, int width, int height) throws IOException, WriterException {
        // 将对象序列化为 JSON 字符串
        String jsonString = objectMapper.writeValueAsString(object);

        // 生成二维码图片
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(jsonString, BarcodeFormat.QR_CODE, width, height);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
        return outputStream.toByteArray();
    }

    /**
     * 将对象生成二维码并返回 Base64 编码的字符串
     *
     * @param object 需要生成二维码的对象
     * @param width  二维码宽度
     * @param height 二维码高度
     * @return Base64 编码的二维码图片
     */
    public static <T> String generateQRCodeBase64(T object, int width, int height) throws IOException, WriterException {
        byte[] qrCodeImage = generateQRCodeImage(object, width, height);
        return java.util.Base64.getEncoder().encodeToString(qrCodeImage);
    }
}
