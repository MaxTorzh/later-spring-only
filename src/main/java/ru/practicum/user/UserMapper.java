package ru.practicum.user;

import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component
public class UserMapper implements Function<User, UserDto> {

    @Override
    public UserDto apply(User user) {
        if (user == null) {
            return null;
        }

        return new UserDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRegistrationDate(),
                user.getState()
        );
    }

    public User toUser(UserCreationDto userCreationDto) {
        if (userCreationDto == null) {
            return null;
        }

        User user = new User();
        String[] nameParts = splitName(userCreationDto.getName());
        user.setFirstName(nameParts[0]);
        user.setLastName(nameParts[1]);
        user.setEmail(userCreationDto.getEmail());
        user.setState(userCreationDto.getState());

        return user;
    }

    public void updateUserFromDto(UserCreationDto userCreationDto, User user) {
        if (userCreationDto == null || user == null) {
            return;
        }
        String[] nameParts = splitName(userCreationDto.getName());
        user.setFirstName(nameParts[0]);
        user.setLastName(nameParts[1]);
        user.setEmail(userCreationDto.getEmail());
        user.setState(userCreationDto.getState());
    }

    private String[] splitName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return new String[] {"", ""};
        }

        String[] parts = fullName.trim().split("\\s", 2);
        if (parts.length == 1) {
            return new String[] {parts[0], ""};
        }
        return new String[] {parts[0], parts[1]};
    }
}
