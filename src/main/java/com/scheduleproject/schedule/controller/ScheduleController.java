package com.scheduleproject.schedule.controller;

import com.scheduleproject.schedule.dto.*;
import com.scheduleproject.schedule.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 이 클래스의 메서드 리턴값을 JSON으로 자동 변환해서 응답한다는 표시
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    // 생성
    @PostMapping("/schedules")
    public ResponseEntity<CreateScheduleResponse> create(
            @RequestBody CreateScheduleRequest request
    ) {
        CreateScheduleResponse response = scheduleService.createSchedule(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 단건 조회
    @GetMapping("/schedules/{id}")
    public ResponseEntity<GetScheduleResponse> getSchedule(
            @PathVariable Long id
    ) {
        GetScheduleResponse response = scheduleService.getSchedule(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // 전체 조회
    @GetMapping("/schedules")
    public ResponseEntity<List<GetScheduleResponse>> getSchedules() {
        List<GetScheduleResponse> response = scheduleService.getSchedules();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // 일정 수정
    // PATCH - 일부만 바꾸는 게 가능
    // PUT - 전체를 통째로 바꿔야 함
    @PatchMapping("/schedules/{id}")
    public ResponseEntity<UpdateScheduleResponse> updateSchedule(
            @PathVariable Long id, // 주소창의 {id} 부분을 그대로 받아옴 ex) schedules/3 -> id3
            @RequestBody UpdateScheduleRequest request // @RequestBody - 요청 본문(JSON)을 dto 객체로 변환
    ) {
        UpdateScheduleResponse response = scheduleService.update(id, request);

        return ResponseEntity.ok(response); // 상태코드 200으로 결과 응답
    }

    // 일정 삭제
    @DeleteMapping("/schedules/{id}") // DELETE 방식으로 "/schedules/{id}" 요청이 들어오면 실행
    public ResponseEntity<Void> deleteSchedule(
            @PathVariable Long id // 주소창의 {id}를 받아옴
    ) {
        scheduleService.deleteSchedule(id);

        // 삭제는 돌려줄 데이터가 없으니 body 없이 상태코드만 응답
        // 204 No Content = "요청은 성공했지만, 응답으로 줄 내용은 없다." 라는 의미
        return ResponseEntity.ok().build();
    }

}
