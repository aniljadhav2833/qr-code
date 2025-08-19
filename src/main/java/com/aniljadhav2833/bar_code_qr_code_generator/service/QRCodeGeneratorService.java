package com.aniljadhav2833.bar_code_qr_code_generator.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Path;

@Service
public class QRCodeGeneratorService {

    @Value("${merchant.id}")
    private String mCId;

    @Value("${upi.path}")
    private String upiUriPath;

    public void generateQRCodeImage(String upiId, String payeeName, String txnId, String note, double amount, int width, int height, String filePath) throws WriterException, IOException {
        String upiUri = String.format(
                upiUriPath,
                upiId,
                URLEncoder.encode(payeeName, StandardCharsets.UTF_8),
                mCId,
                txnId,
                txnId,
                URLEncoder.encode(note, StandardCharsets.UTF_8),
                amount
        );

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(upiUri , BarcodeFormat.QR_CODE,width,height);
        Path path = FileSystems.getDefault().getPath(filePath);
        MatrixToImageWriter.writeToPath(bitMatrix,"PNG",path);
    }

    public byte[] getQRCodeImage(String upiId, String payeeName, String txnId, String note,  double amount, int width, int height) throws WriterException, IOException {


        String upiUri = String.format(
                upiUriPath,
                upiId,
                URLEncoder.encode(payeeName, StandardCharsets.UTF_8),
                mCId,
                txnId,
                txnId,
                URLEncoder.encode(note, StandardCharsets.UTF_8),
                amount
        );
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(upiUri, BarcodeFormat.QR_CODE,width,height);

        ByteArrayOutputStream pngOutputStream  = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix,"PNG",pngOutputStream);
        return pngOutputStream.toByteArray();
    }

}
