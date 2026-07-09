package com.scheduleproject.schedule.dto;

import lombok.Getter;

@Getter
public class GetScheduleResponse {
    private final String title;
    private final String contents;
    private final String authorName;

    public GetScheduleResponse(String title, String contents, String authorName) {
        this.title = title;
        this.contents = contents;
        this.authorName = authorName;
    }
}
