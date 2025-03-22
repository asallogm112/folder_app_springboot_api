package com.chen.controller;

import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ImageCtrl {
    
    private static final String IMAGE_FOLDER = "/Users/chen/Desktop/aa";
    
    @GetMapping("/")
    public String listImages(ModelMap model) {
    
        File folder = new File(IMAGE_FOLDER);
        List<String> imageNames = new ArrayList<>();
        for (File file : folder.listFiles()) {
            if (file.isFile() && file.getName().endsWith("jpeg")) {
                imageNames.add(file.getName());
                System.err.println(file.getName());
            }
        }
        model.addAttribute("imageNames", imageNames);
        
        return "index";
    }
    
    @GetMapping("/images/{imageName:.+}")
    public ResponseEntity<Object> downloadImage(@PathVariable("imageName") String imageName)
            throws FileNotFoundException {
    
        System.err.println("imageName:" + imageName);
        
        File file = new File(IMAGE_FOLDER + "/" + imageName);
        InputStreamResource resource = new InputStreamResource(new FileInputStream(file));
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + imageName);
        return ResponseEntity.ok()
                .headers(headers)
                .contentLength(file.length())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}

