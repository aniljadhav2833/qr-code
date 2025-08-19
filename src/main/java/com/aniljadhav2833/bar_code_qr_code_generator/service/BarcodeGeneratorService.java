package com.aniljadhav2833.bar_code_qr_code_generator.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import lombok.Setter;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.Collectors;

@Service
public class BarcodeGeneratorService {

    public void generateBarcodeImage(String text, String displayText, int width, int height, String filePath)
            throws WriterException, IOException {
        BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.CODE_128, width, height);


        BufferedImage barcodeImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        int newHeight = height + 40;

        BufferedImage combined = new BufferedImage(width, newHeight, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = combined.createGraphics();

        // White background
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, newHeight);

        // Draw barcode
        g.drawImage(barcodeImage, 0, 0, null);

        // Draw text
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 24));
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(displayText);
        int x = (width - textWidth) / 2;  // center text
        int y= height + 25;
        g.drawString(displayText.substring(0,1), 40, y);
        g.drawString(String.join(" ", displayText.substring(1, 6).split("")), 90, y);
        g.drawString(String.join(" ", displayText.substring(6, 11).split("")), 220, y);
        g.drawString(displayText.substring(11), 350, y);

        g.dispose();

        Path path = Paths.get(filePath);

        if (!Files.exists(path.getParent())) {
            Files.createDirectories(path.getParent());
        }

        // Write to byte array
        ImageIO.write(combined, "PNG", path.toFile());

    }

    public byte[] getBarcodeImage(String text, String displayText, int width, int height)
            throws WriterException, IOException {
        BitMatrix bitMatrix = new MultiFormatWriter().encode(text, BarcodeFormat.CODE_128, width, height);


        BufferedImage barcodeImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
        int newHeight = height + 40;

        BufferedImage combined = new BufferedImage(width, newHeight, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = combined.createGraphics();

        // White background
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, newHeight);

        // Draw barcode
        g.drawImage(barcodeImage, 0, 0, null);

        // Draw text
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.PLAIN, 24));
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(displayText);
        int x = (width - textWidth) / 2;  // center text
        int y= height + 25;
        g.drawString(displayText.substring(0,1), 40, y);
        g.drawString(String.join(" ", displayText.substring(1, 6).split("")), 90, y);
        g.drawString(String.join(" ", displayText.substring(6, 11).split("")), 220, y);
        g.drawString(displayText.substring(11), 350, y);

        g.dispose();

        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
        // Write to byte array
        ImageIO.write(combined, "PNG", pngOutputStream);

        return pngOutputStream.toByteArray();
    }

}
