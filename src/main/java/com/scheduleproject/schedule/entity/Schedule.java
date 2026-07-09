package com.scheduleproject.schedule.entity;

import com.scheduleproject.user.entity.User;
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

    @ManyToOne(fetch = FetchType.LAZY) //  ManyToOne: "여러 개의 일정(Many)이 한 명의 유저(One)에 속한다"는 관계
    @JoinColumn(name = "user_id")
    // 실제 DB의 schedules 테이블에 "user_id" 라는 외래키(FK) 컬럼 생성
    private User user;

    public Schedule(String title, String contents, User user) {
        this.title = title;
        this.contents = contents;
        this.user = user;
    }

    public void update(String title, String contents) {
        this.title = title;
        this.contents = contents;
    }
}