package ankhoa.auth.service.impl;

import ankhoa.auth.dto.UserDto;
import ankhoa.auth.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import ankhoa.auth.mapper.UserMapper;
import ankhoa.auth.model.User;
import org.springframework.stereotype.Service;
import ankhoa.auth.repository.UserRepository;
import ankhoa.auth.service.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto getByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("Not found user with username: " + username));
        return userMapper.map(user);
    }

    @Override
    public UserDto getById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Not found user with id: " + id));
        return userMapper.map(user);
    }
}
