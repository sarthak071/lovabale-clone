package com.sarthak.lovable_clone.service;

import com.sarthak.lovable_clone.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
