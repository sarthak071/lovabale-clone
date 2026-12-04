package com.sarthak.lovable_clone.dto.member;

import com.sarthak.lovable_clone.enums.ProjectRole;

public record InviteMemberRequest(
        String email,
        ProjectRole role
) {
}
