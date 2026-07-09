package com.scheduleproject.schedule.service;

import com.scheduleproject.schedule.dto.*;
import com.scheduleproject.schedule.entity.Schedule;
import com.scheduleproject.schedule.repository.ScheduleRepository;
import com.scheduleproject.user.entity.User;
import com.scheduleproject.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service // '비지니스 로직을 처리하는 클래스' 라고 스프링에게 등록하는 표시
@RequiredArgsConstructor // final로 선언된 필드를 파라미터로 받는 생성자를 자동으로 생성 (의존성 주입용)
public class ScheduleService {
    private final ScheduleRepository scheduleRepository; // 창고 관리인 데려오기
    private final UserRepository userRepository;

    @Transactional // @Transactionnal DB 작업을 하나의 묶음으로 처리, 중간에 에러발생하면 전부 롤백됨(취소)
    public CreateScheduleResponse createSchedule(CreateScheduleRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow(
                () -> new IllegalArgumentException("해당 유저가 존재하지 않습니다.")
        );
        Schedule schedule = new Schedule(request.getTitle(), request.getContents(), user);
        scheduleRepository.save(schedule);

        return new CreateScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContents(),
                schedule.getUser().getUsername(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }
    // 단건 조회
    @Transactional(readOnly = true) // <- read only = true 데이터를 저장하지 않고, 읽기만 하겠다는 의미
    public GetScheduleResponse getSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("일정을 찾지 못했습니다."));

        return new GetScheduleResponse(
                schedule.getTitle(),
                schedule.getContents(),
                schedule.getUser().getUsername()
        );
    }
    // 전체 조회
    @Transactional(readOnly = true)
    public List<GetScheduleResponse> getSchedules() {
        List<Schedule> schedules = scheduleRepository.findAll();
        List<GetScheduleResponse> response = new ArrayList<>(); // <- new ArrayList 빈 리스트라는 의미 (null이 아닌 숫자 0으로 생각)
        for (Schedule schedule : schedules) {
            GetScheduleResponse responseSchedule = new GetScheduleResponse(
                    schedule.getTitle(),
                    schedule.getContents(),
                    schedule.getUser().getUsername()
            );
            response.add(responseSchedule);
        }
        return response;
    }
    // 일정 수정
    @Transactional
    public UpdateScheduleResponse update (Long id,UpdateScheduleRequest request) {
        // id로 DB에서 일정을 찾아오고, 없으면 예외처리 (.orElseThrow)
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("해당 일정이 존재하지 않습니다."));

        // request 안에 있는 새 제목과 내용으로 Entity 값 변경 (더티체킹으로 자동 저장)
        schedule.update(request.getTitle(), request.getContents());

        // 응답용 DTO로 변환해서 반환
        return new UpdateScheduleResponse(
                schedule.getId(),
                schedule.getTitle(),
                schedule.getContents(),
                schedule.getUser().getUsername(),
                schedule.getCreatedAt(),
                schedule.getModifiedAt()
        );
    }
    // 일정 삭제
    @Transactional
    public void deleteSchedule(Long id) {
        Schedule schedule = scheduleRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("해당 일정이 존재하지 않습니다.")
        );
        scheduleRepository.delete(schedule); // findById로 찾은 Entity 삭제
    }
}
