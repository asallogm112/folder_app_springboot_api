package com.chen.mapper.extend;

import com.chen.entity.extend.MomentExtend;
import com.chen.mapper.MomentMapper;

import java.util.List;

public interface MomentMapperExtend extends MomentMapper{
    
    List<MomentExtend> selectByDate(int cursor_id, int page_size, String create_date);

	int selectCountById(String user_id);
	
	List<MomentExtend> selectListByUser_id(int cursor_id, int page_size, String user_id);
	
	List<MomentExtend> selectRecommend(int cursor_id, int page_size);
}