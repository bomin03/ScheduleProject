package com.scheduleproject.schedule.dto;

import lombok.Getter;

@Getter
public class GetScheduleResponse {
    private final String title;
    private final String contents;
    private final String username;

    public GetScheduleResponse(String title, String contents, String username) {
        this.title = title;
        this.contents = contents;
        this.username = username;
    }
}
