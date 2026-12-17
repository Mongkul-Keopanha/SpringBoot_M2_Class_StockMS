package kh.edu.istad.stockMS.mapper;

import kh.edu.istad.stockMS.dto.UserCreateRequest;
import kh.edu.istad.stockMS.dto.UserResponse;
import kh.edu.istad.stockMS.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse mapUserToUserResponse(User user);

    User fromCreateUserRequest(UserCreateRequest createUserRequest);
}
