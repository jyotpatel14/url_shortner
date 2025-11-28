package com.jyot.ShortifyURL.service;

import com.jyot.ShortifyURL.dtos.user.UserRequest;
import com.jyot.ShortifyURL.dtos.user.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    UserResponse getUser(String id);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(String id, UserRequest request);

    void deleteUser(String id);
}

