package com.digitalshepherd.howmoney.controller;

import com.digitalshepherd.howmoney.common.Result;
import com.digitalshepherd.howmoney.dto.SubscriptionSaveDTO;
import com.digitalshepherd.howmoney.entity.Subscription;
import com.digitalshepherd.howmoney.service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    /**
     * 新增或编辑订阅。
     * 若请求体中携带 id 则执行更新，否则执行新增。
     */
    @PostMapping
    public Result<Subscription> saveOrUpdate(@Valid @RequestBody SubscriptionSaveDTO dto) {
        Subscription entity = subscriptionService.saveOrUpdateSubscription(dto);
        return Result.success(entity);
    }
}
