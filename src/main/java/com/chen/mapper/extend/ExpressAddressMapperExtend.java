package com.chen.mapper.extend;

import java.util.List;

import com.chen.entity.ExpressAddress;
import com.chen.mapper.ExpressAddressMapper;

public interface ExpressAddressMapperExtend extends ExpressAddressMapper {

	List<ExpressAddress> selectById(String user_id);

	ExpressAddress selectByAddressId(String user_id, String address_id);

	int updateById(ExpressAddress record);

	ExpressAddress getDefaultAddress(String user_id);
}
