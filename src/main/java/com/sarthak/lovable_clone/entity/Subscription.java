package com.sarthak.lovable_clone.entity;


import com.sarthak.lovable_clone.enums.SubscriptionStatus;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@FieldDefaults(level = AccessLevel.PRIVATE)
public class Subscription {
    Long id;

    User user;
    Plan plan;
    SubscriptionStatus subscriptionStatus;

    String stripeCustomerId;
    String stripeSubscriptionId;

    Instant currentPeriodStart;
    Instant currentPeriodEnd;
    Boolean cancelPeriodEnd;

    Instant createdAt;
    Instant updatedAt;
}
