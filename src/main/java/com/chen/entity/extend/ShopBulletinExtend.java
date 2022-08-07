package com.chen.entity.extend;

import com.chen.entity.Image;
import com.chen.entity.ShopBulletin;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ShopBulletinExtend extends ShopBulletin{

	private Image cover_image;
	
	private Image detail_image;
	
	private Image detail_video;
}
