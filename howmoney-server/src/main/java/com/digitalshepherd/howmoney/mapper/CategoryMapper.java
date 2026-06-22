package com.digitalshepherd.howmoney.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.digitalshepherd.howmoney.entity.Category;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CategoryMapper extends BaseMapper<Category> {
}
