package com.chen.bo;

import lombok.Data;

@Data
public class TextStyle {

	private String text;
	private String text_color;
	private String border_color;
	private String bg_color;
	private String h5_url;
	private String icon_url;

	// 只允许使用静态方法
	private TextStyle() {
	}

	// 红底 白字
	public static TextStyle getDefaultStyle(String tag_name) {

		TextStyle tag = new TextStyle();

		tag.text = tag_name;
		tag.text_color = "#FFFFFF";
		tag.border_color = null;
		tag.bg_color = "#E9455A";

		return tag;
	}

	// 红底 白字
	public static TextStyle getOfficialStyle() {

		TextStyle textStyle = new TextStyle();

		textStyle.text = "官方";
		textStyle.text_color = "#ffffff";
		textStyle.border_color = "#cc3333";

		return textStyle;
	}

	public static TextStyle getBrandStyle(String text) {

		TextStyle textStyle = new TextStyle();

		textStyle.text = text;
		textStyle.text_color = "#ffffff";
		textStyle.bg_color = "#cc3333";

		return textStyle;
	}

	public static TextStyle getColorStyle(String text, String text_color, String border_color, String bg_color) {

		TextStyle textStyle = new TextStyle();

		textStyle.text = text;
		textStyle.text_color = text_color;
		textStyle.border_color = border_color;
		textStyle.bg_color = bg_color;

		return textStyle;
	}

	public static TextStyle getFullStyle(String text, String text_color, String border_color, String bg_color,
			String h5_url, String icon_url) {

		TextStyle textStyle = new TextStyle();

		textStyle.text = text;
		textStyle.text_color = text_color;
		textStyle.border_color = border_color;
		textStyle.bg_color = bg_color;
		textStyle.h5_url = h5_url;
		textStyle.icon_url = icon_url;

		return textStyle;
	}

}
