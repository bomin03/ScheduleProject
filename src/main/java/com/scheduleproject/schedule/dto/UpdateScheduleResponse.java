package com.scheduleproject.schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;

// 수정
@Getter
public class UpdateScheduleResponse {

    private Long id;
    private String title;
    private String contents;
    private String authorName;
    private LocalDateTime createAt;
    private LocalDateTime modifiedAt;

    // Entity를 받아서 필요한 값만 뽑아 담는 생성자
    public UpdateScheduleResponse(Long id, String title, String contents, String authorName,
                                  LocalDateTime createAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.title = title;
        this.contents = contents;
        this.authorName = authorName;
        this.createAt = createAt;
        this.modifiedAt = modifiedAt;
    }
}
