package kh.edu.istad.restapi.controller;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

// @RestController, this annotation is for working with API
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    @GetMapping("paging")
    public Page<UserResponse> getAllUserWithPaging(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "25") int pageSize
    ){
        return userService.getAllUserWithPaging(pageNumber, pageSize);
    }

    @GetMapping
    public List<UserResponse> getAllUser() {
        return userService.getAllUser();
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable UUID id) {
        return userService.getUserById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(
            @RequestBody UserCreateRequest createRequest)
    {
       return userService.createUser(createRequest);
    }

    @PatchMapping("/{id}")
    public UserResponse updateUser(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest request
    ) {
        return userService.updateUserById(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public String deleteUser(@PathVariable UUID id) {
        userService.deleteUserById(id);
        return "User ID: "+ id +" is successfully deleted.";
    }

}
