package com.sarthak.lovable_clone.service;

import com.sarthak.lovable_clone.dto.subscription.PlanResponse;
import com.sarthak.lovable_clone.dto.subscription.SubscriptionResponse;

import java.util.List;

public interface PlanService {
    List<PlanResponse> getAllActivePlans();

    SubscriptionResponse getCurrentSubscription(Long userId);
}
