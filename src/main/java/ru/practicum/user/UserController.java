package ru.practicum.user;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(userMapper)
                .collect(Collectors.toList());
    }

    @PostMapping
    public UserDto saveNewUser(@RequestBody UserCreationDto userCreationDto) {
        User user = userMapper.toUser(userCreationDto);
        User savedUser = userService.saveUser(user);
        return userMapper.apply(savedUser);
    }
}
