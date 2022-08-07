package com.chen.entity.extend;

import java.util.List;

import com.chen.entity.SkuSpec;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class SkuSpecExtend extends SkuSpec {

	private List<SkuSpec> sku_item_list;
}
