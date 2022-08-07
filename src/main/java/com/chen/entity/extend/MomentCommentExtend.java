package com.chen.entity.extend;

import com.chen.entity.MomentComment;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class MomentCommentExtend extends MomentComment{
    
	UserExtend user;
	
	ShopExtend shop;
}