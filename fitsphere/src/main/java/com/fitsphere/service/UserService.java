package com.fitsphere.service;

import com.fitsphere.dto.RegisterRequest;
import com.fitsphere.dto.UserResponse;
import com.fitsphere.entities.User;
import com.fitsphere.repository.UserReository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserReository userReository;

    public UserResponse mapToResponse(User user) {

        UserResponse userResponse = new UserResponse();

        userResponse.setId(user.getId());
        userResponse.setEmail(user.getEmail());
        userResponse.setPassword(user.getPassword());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setCreatedAt(user.getCreatedAt());
        userResponse.setUpdatedAt(user.getUpdatedAt());

        return userResponse;
    }


    public UserResponse register(RegisterRequest request) {
        LocalDateTime now = LocalDateTime.now(ZoneOffset.UTC);
        User user = new User(
                request.getId(),
                request.getEmail(),
                request.getPassword(),
                request.getFirstName(),
                request.getLastName(),
                now,
                now,
                List.of(),
                List.of());
        User savedUser = userReository.save(user);
      return  mapToResponse(savedUser);
    }
}
