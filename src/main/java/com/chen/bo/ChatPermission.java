package com.chen.bo;

public enum ChatPermission {

	All(0, "所有人"),
	I_Followed(1, "我关注的人"),
	Follows_Me(2, "关注我的人"),
	Follows_Each_Other(3, "互相关注的人"),
	Stranger_3_Msgs(4, "陌生人3条消息"),
	Refuse_All(5, "拒绝所有消息");

	private int value;
	private String who;

	private ChatPermission(int value, String who) {
		this.value = value;
		this.who = who;
	}

	public int getValue() {
		return value;
	}

	public void setValue(int value) {
		this.value = value;
	}

	public String getWho() {
		return who;
	}

	public void setWho(String who) {
		this.who = who;
	}

	public static String whoOf(int value) {
		for (ChatPermission chat : values()) {
			if (chat.getValue() == value) {
				return chat.getWho();
			}
		}
		return "所有人";
	}
}
