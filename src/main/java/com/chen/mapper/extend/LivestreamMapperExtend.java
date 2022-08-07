package com.chen.mapper.extend;

import com.chen.entity.Livestream;
import com.chen.entity.extend.LivestreamExtend;
import com.chen.mapper.LivestreamMapper;

import java.util.List;

public interface LivestreamMapperExtend  extends LivestreamMapper {

    List<Livestream> selectList();
    List<Livestream> selectInHour(int timestamp);
    
    List<LivestreamExtend> selectRecommend();
    void update_unpublish(Livestream livestream);
}
