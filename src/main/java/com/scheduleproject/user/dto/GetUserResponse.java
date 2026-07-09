package com.scheduleproject.user.dto;

import lombok.Getter;

@Getter
public class GetUserResponse {

    private final Long id; // 유저는 나중에 일정이랑 연관관계 맺을 떄 id가 필요하여 미리 포함
    private final String username;
    private final String email;

    public GetUserResponse(Long id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }
}
