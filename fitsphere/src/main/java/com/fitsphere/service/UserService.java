package com.fitsphere.service;

import com.fitsphere.entities.User;
import com.fitsphere.repository.UserReository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserReository userReository;

    public User register(User user) {
      return  userReository.save(user);
    }
}
