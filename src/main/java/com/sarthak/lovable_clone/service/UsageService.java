package com.sarthak.lovable_clone.service;

import com.sarthak.lovable_clone.dto.subscription.PlanLimitsResponse;
import com.sarthak.lovable_clone.dto.subscription.UsageTodayResponse;

public interface UsageService {
    UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitOfUser(Long userId);
}
