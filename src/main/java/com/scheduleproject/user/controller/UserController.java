package com.scheduleproject.user.controller;

import com.scheduleproject.user.dto.*;
import com.scheduleproject.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 생성
    @PostMapping("/users")
    public ResponseEntity<CreateUserResponse> createUser(@RequestBody CreateUserRequest request) {
        CreateUserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response); // 201 Created
    }

    // 단건 조회
    @GetMapping("/users/{id}")
    public ResponseEntity<GetUserResponse> getUser(@PathVariable Long id) {
        GetUserResponse response = userService.getUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // 전체 조회
    @GetMapping("/users")
    public ResponseEntity<List<GetUserResponse>> getAllUsers() {
        List<GetUserResponse> response = userService.getUsers();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // 수정
    @PatchMapping("/users/{id}")
    public ResponseEntity<UpdateUserResponse>updateUser(
            @PathVariable Long id,
            @RequestBody UpdateUserRequest request) {
        UpdateUserResponse response = userService.updateUser(id, request);
        return ResponseEntity.ok(response);
    }

    // 삭제
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
