package ankhoa.auth.mapper;

import ankhoa.auth.dto.UserDto;
import ankhoa.auth.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto map(User user);
}
