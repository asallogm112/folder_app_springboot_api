package com.chen.bo;

import java.util.List;

import com.chen.entity.HomeNavigate;

import lombok.Data;

@Data
public class HomeModel {

	List<HomeBanner> banner_list;

	List<HomeNavigate> navigate_list;

	List<CatalogModel> catalog_list;

	@Data
	public static class HomeBanner {
		String image_url;
		String h5Url;
		int type;
	}

	@Data
	public static class CatalogModel {
		String catalogId;
		String title;
		String imgUrl;
		String bgColor;
		String nameColor;
		String h5Url;
		int type;
	}
}
