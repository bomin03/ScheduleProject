package com.scheduleproject.schedule.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class BaseEntity {

    @CreatedDate // 처음 저장될 때 한 번 자동으로 현재시간 기록
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate // 저장, 수정 상관없이 값이 바뀔 때마다 자동으로 현재시간 갱신
    private LocalDateTime modifiedAt;
}

