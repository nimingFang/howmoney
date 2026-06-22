package com.digitalshepherd.howmoney.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.digitalshepherd.howmoney.entity.Subscription;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SubscriptionMapper extends BaseMapper<Subscription> {
}
