package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.Image;
import com.chen.mapper.ImageMapper;

public interface ImageMapperExtend extends ImageMapper{ 
    
    List<Image> selectImageListBy_id(String image_id);
    
    void insertBatch(List<Image> image_list);
    
    Image selectImageBy_id(String image_id); //order by create time desc limit 1
}