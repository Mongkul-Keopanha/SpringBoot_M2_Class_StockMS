package kh.edu.istad.stockMS.service.Impl;

import kh.edu.istad.stockMS.dto.UserCreateRequest;
import kh.edu.istad.stockMS.dto.UserUpdateRequest;
import kh.edu.istad.stockMS.dto.UserResponse;
import kh.edu.istad.stockMS.mapper.UserMapper;
import kh.edu.istad.stockMS.model.User;
import kh.edu.istad.stockMS.repository.UserRepository;
import kh.edu.istad.stockMS.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> getAllUserWithPaging(int pageNumber, int sizeNumber) {
        Pageable pageable = PageRequest.of(pageNumber, sizeNumber);
        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public List<UserResponse> getAllUser() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getUserById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Not Found."
                ));
    }

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        //         Validate conflicting username
        //        Validate User already exist
        if (userRepository.checkUsername(request.username())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Username already exist");
        }

//       repository.findByUsername(request.username()).ifPresent(
//               user -> {throw new ResponseStatusException(HttpStatus.CONFLICT, "User already exist");}
//       );

        if(userRepository.existsByUsername(request.username())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username Already Exists");
        };

        // transfer or map dto to entity
        User newUser = userMapper.fromCreateUserRequest(request);
        newUser.setActive(Boolean.TRUE);

        userRepository.save(newUser);

        return userMapper.mapUserToUserResponse(newUser);
    }

    @Override
    public UserResponse updateUserById(UUID id, UserUpdateRequest request) {
        User updatedUser = userRepository.findById(id).orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not Found"));

        updatedUser.setName(request.name());
        updatedUser.setActive(request.isActive());
        userRepository.save(updatedUser);

        return userMapper.mapUserToUserResponse(updatedUser);
    }

    @Override
    public void deleteUserById(UUID id) {
        userRepository.deleteById(id);
    }


}
