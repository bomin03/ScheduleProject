package com.scheduleproject.schedule.repository;

import com.scheduleproject.schedule.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {
    // JpaRepository를 상속 받으면 finsId, save, delete 등이 자동으로 생성
    // <Schedule, Long> = "Schedule entity를 다루고, PK(primary Key) 타입은 Long이다" 라는 의미
}
