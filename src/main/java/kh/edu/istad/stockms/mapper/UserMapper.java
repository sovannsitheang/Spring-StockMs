package kh.edu.istad.stockms.mapper;


import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    //    What is source?
//    What is target?
    UserResponse mapUserToUserResponse(User user);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
}
