package ru.practicum.user;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @ToString
public class UserCreationDto {
    private String name;
    private String email;
    private UserState state;
}
