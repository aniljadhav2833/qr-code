package com.aniljadhav2833.bar_code_qr_code_generator.controller;

import com.aniljadhav2833.bar_code_qr_code_generator.service.BarcodeGeneratorService;
import com.aniljadhav2833.bar_code_qr_code_generator.service.QRCodeGeneratorService;
import com.google.zxing.WriterException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@RestController
@RequestMapping("/api/code")
@RequiredArgsConstructor
public class CodeController {

    private final BarcodeGeneratorService barcodeGeneratorService;
    private final QRCodeGeneratorService qrCodeGeneratorService;

    @GetMapping("/qr")
    public ResponseEntity<byte[]> generateQRCode(@RequestParam String text) throws WriterException, IOException {
        byte[] image = qrCodeGeneratorService.getQRCodeImage(text, "Anil Jadhav","1234558","For test",10,300, 300);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=qr.png")
                .contentType(MediaType.IMAGE_PNG)
                .body(image);
    }

    @GetMapping("/barcode")
    public ResponseEntity<byte[]> generateBarcode(@RequestParam String text) throws WriterException, IOException {
        if(text.length()==12) {
            byte[] image = barcodeGeneratorService.getBarcodeImage(text, text, 400, 150);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=barcode.png")
                    .contentType(MediaType.IMAGE_PNG)
                    .body(image);
        }else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/barcode2")
    public ResponseEntity<?> generateBarcode2(@RequestParam String text) throws WriterException, IOException {

        String outputDir = System.getProperty("user.home") + "/Downloads/barcodes";
        Files.createDirectories(Paths.get(outputDir));
        String filePath = outputDir + "/" + text + ".png";
        if(text.length()==12) {

            barcodeGeneratorService.generateBarcodeImage(text, text, 400, 150, filePath);
            return ResponseEntity.ok().build();
        }else {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/qr2")
    public ResponseEntity<?> generateQRCode2(@RequestParam String text) throws WriterException, IOException {

        String outputDir = System.getProperty("user.home") + "/Downloads/barcodes";
        Files.createDirectories(Paths.get(outputDir));
        String filePath = outputDir + "/" + text + ".png";
        if(!text.isBlank()) {
            qrCodeGeneratorService.generateQRCodeImage(text, "Anil Jadhav","1234558","For test",10,300, 300,filePath);
            return ResponseEntity.ok().build();
        }else {
            return ResponseEntity.badRequest().build();
        }
    }
}
