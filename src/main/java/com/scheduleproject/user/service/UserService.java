package com.scheduleproject.user.service;

import com.scheduleproject.user.dto.*;
import com.scheduleproject.user.entity.User;
import com.scheduleproject.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository; // 창고 관리인 호출

    // 생성
    @Transactional
    public CreateUserResponse createUser(CreateUserRequest request) {
        User user = new User(request.getUsername(), request.getEmail());
        userRepository.save(user); // DB에 저장

        return new CreateUserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    // 단건 조회
    @Transactional(readOnly = true) // 읽기(조회)만 해서 read only
    public GetUserResponse getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("해당 유저가 존재하지 않습니다."));
        return new GetUserResponse(user.getId(), user.getUsername(),user.getEmail());
    }

    // 전체 조회
    @Transactional(readOnly = true)
    public List<GetUserResponse> getUsers() {
        List<User> users = userRepository.findAll();
        List<GetUserResponse> response = new ArrayList<>(); // 빈 리스트로 시작

        for (User user : users) {
            response.add(new GetUserResponse(user.getId(), user.getUsername(), user.getEmail()));
        }
        return response;
    }

    // 수정
    @Transactional
    public UpdateUserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("해당 유저가 존재하지 않습니다."));

        user.update(request.getUsername(), request.getEmail()); // 더티체킹으로 자동 저장

        return new UpdateUserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getCreatedAt(),
                user.getModifiedAt()
        );
    }

    // 삭제
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("해당 유저가 존재하지 않습니다."));

        userRepository.delete(user);
    }
}

