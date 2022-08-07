package com.chen.entity.extend;

import java.util.List;

import com.chen.entity.Image;
import com.chen.entity.Moment;
import com.chen.entity.Shop;
import com.chen.entity.User;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class MomentExtend extends Moment {

	private List<Image> image_list;
	
	private Image video;
	
	private Image vr_image;

	private int comments_count;

	private User user;

	private Shop shop;
}