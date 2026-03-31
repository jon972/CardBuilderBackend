package hage.jonathan.cardbuilder.mapper;

import hage.jonathan.cardbuilder.dto.UserDto;
import hage.jonathan.cardbuilder.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDto toUserDto(User user) {
        UserDto userDto = new UserDto(user.getUsername());

        return userDto;
    }
}
