package com.scheduleproject.schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;

// 수정
@Getter
public class UpdateScheduleResponse {

    private Long id;
    private String title;
    private String contents;
    private String username;
    private LocalDateTime createAt;
    private LocalDateTime modifiedAt;

    // Entity를 받아서 필요한 값만 뽑아 담는 생성자
    public UpdateScheduleResponse(Long id, String title, String contents, String usernamee,
                                  LocalDateTime createAt, LocalDateTime modifiedAt) {
        this.id = id;
        this.title = title;
        this.contents = contents;
        this.username = usernamee;
        this.createAt = createAt;
        this.modifiedAt = modifiedAt;
    }
}
