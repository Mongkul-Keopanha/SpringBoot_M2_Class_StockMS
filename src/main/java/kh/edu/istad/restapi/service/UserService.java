package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

//    List<User> getAll();
    List<UserResponse> getAllUser();
    Page<UserResponse> getAllUserWithPaging(int pageNumber, int sizeNumber);

    void deleteUserById(UUID id);

    UserResponse createUser(UserCreateRequest request);
    UserResponse updateUserById(UUID id, UserUpdateRequest request);
    UserResponse getUserById(UUID id);

}
