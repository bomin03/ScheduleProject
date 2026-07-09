package com.scheduleproject.schedule.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "schedules") // "schedule" 테이블과 연결
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Schedule extends BaseEntity {

    @Id // 기본키 (PK)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // DB가 알아서 id번호를 자동으로 지정해줌
    private Long id;

    @Column(nullable = false, length = 20)
    private String title; // 일정 제목

    @Column(nullable = false, length = 100)
    private String contents; // 일정 내용

    @Column(nullable = false, length = 50)
    private String authorName; // 일정 작성자

    public Schedule(String title, String contents, String authorName) {
        this.title = title;
        this.contents = contents;
        this.authorName = authorName;
    }
    public void update(String title, String contents) {
        this.title = title;
        this.contents = contents;
    }
}