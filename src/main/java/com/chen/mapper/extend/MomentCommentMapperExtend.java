package com.chen.mapper.extend;

import com.chen.entity.extend.MomentCommentExtend;
import com.chen.mapper.MomentCommentMapper;

import java.util.List;

public interface MomentCommentMapperExtend extends MomentCommentMapper {

	List<MomentCommentExtend> select_comment_list(String moment_id, String reply_to_cid);

	MomentCommentExtend selectCommentBy_id(String moment_id, String comment_id);

	Integer select_comment_counts(String moment_id);

	Integer select_reply_counts(String moment_id, String comment_id);

	void deleteByCommentId(String comment_id);
}