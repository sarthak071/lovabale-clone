package com.sarthak.lovable_clone.service.impl;

import com.sarthak.lovable_clone.dto.subscription.PlanResponse;
import com.sarthak.lovable_clone.dto.subscription.SubscriptionResponse;
import com.sarthak.lovable_clone.service.PlanService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanServiceImpl implements PlanService {
    @Override
    public List<PlanResponse> getAllActivePlans() {
        return List.of();
    }

    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }
}
