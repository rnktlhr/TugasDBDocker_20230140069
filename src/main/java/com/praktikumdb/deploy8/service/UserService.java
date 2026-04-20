package com.praktikumdb.deploy8.service;

import com.praktikumdb.deploy8.model.User;
import com.praktikumdb.deploy8.repository.UserRepoitory;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    private final UserRepoitory userRepository;

    public UserService(UserRepoitory userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User request) {
        request.setId(UUID.randomUUID().toString());
        return userRepository.save(request);
    }
}
