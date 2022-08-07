package com.chen.entity.extend;

import com.chen.entity.Livestream;
import lombok.Data;

@Data
public class LivestreamExtend extends Livestream {
    
    public UserExtend user;
    public boolean is_following;
}
