package com.nkh.usermanagement.service.impl;

import com.nkh.usermanagement.entity.User;
import com.nkh.usermanagement.repository.UserRepo;
import com.nkh.usermanagement.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepo userRepo;


    @Override
    public List<User> getUsers() {
        return userRepo.findAll();
    }
}
