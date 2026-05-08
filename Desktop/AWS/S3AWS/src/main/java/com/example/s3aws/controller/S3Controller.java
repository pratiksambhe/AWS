package com.example.s3aws.controller;

import com.example.s3aws.service.S3Service;
import org.springframework.context.annotation.Primary;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/aws")
public class S3Controller {

    private final S3Service s3Service;

    public S3Controller(S3Service s3Service) {
        this.s3Service = s3Service;
    }

    @PostMapping("/uploadfile")
    public String uploadFile(@RequestParam MultipartFile file) throws IOException {
    return s3Service.uploadFile(file);
    }

    @GetMapping("/downloadfile/{key}")
    public byte[] downloadFile(@PathVariable String key) {
    return s3Service.downloadFile(key);
    }

}
