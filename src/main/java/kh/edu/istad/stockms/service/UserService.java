package kh.edu.istad.stockms.service;


import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {


    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);


    UserResponse create(UserCreateRequest userCreateRequest);

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);


    // logic here

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

}