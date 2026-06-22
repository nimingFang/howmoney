package com.digitalshepherd.howmoney.service;

import com.digitalshepherd.howmoney.dto.SubscriptionSaveDTO;
import com.digitalshepherd.howmoney.entity.Subscription;

public interface SubscriptionService {

    /**
     * 新增或更新订阅。
     * 若 DTO 中 id 为空则执行新增，否则执行更新。
     *
     * @param dto 订阅数据传输对象
     * @return 保存后的订阅实体（含自增 ID）
     */
    Subscription saveOrUpdateSubscription(SubscriptionSaveDTO dto);
}
