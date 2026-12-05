package com.sarthak.lovable_clone.service;

import com.sarthak.lovable_clone.dto.subscription.CheckoutRequest;
import com.sarthak.lovable_clone.dto.subscription.CheckoutResponse;
import com.sarthak.lovable_clone.dto.subscription.PortalResponse;

public interface SubscriptionService {
    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
