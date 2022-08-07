package com.chen.controller;

import com.chen.bo.ParamBody;
import com.chen.bo.ResponseData;
import com.chen.entity.Image;
import com.chen.mapper.extend.ImageMapperExtend;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("image")
public class ImageController {
    
    @Autowired
    ImageMapperExtend imageMapper;
    
    @RequestMapping(value = "upload_images", method = RequestMethod.POST)
    public ResponseData upload_images(@RequestBody ParamBody<List<Image>> body) throws Exception {
        // Map<String,List<Image>>
        try {
            List<Image> image_list = body.getBody();
            if (image_list.size() > 0) {
                imageMapper.insertBatch(image_list);
                Image image = image_list.get(0);
                List<Image> images = imageMapper.selectImageListBy_id(image.getImage_id());
                return ResponseData.success("图片上传成功", images);
            } else {
                return ResponseData.success("图片上传0");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseData.error("图片上传error");
        }
    }
    
    @RequestMapping("deleteBy_id")
    public ResponseData deleteBy_id(int image_id) throws Exception {
        
        imageMapper.deleteByPrimaryKey(image_id);
        return ResponseData.success("删除成功");
    }
}