package ankhoa.auth.service;

import ankhoa.auth.dto.UserDto;

public interface UserService {
    UserDto getByUsername(String username);

    UserDto getById(Integer id);
}
