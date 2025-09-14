package ru.practicum.user;

import lombok.*;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @ToString
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String registrationDate;
    private UserState state;

    public UserDto(Long id, String firstName, String lastName, String email,
                   Instant registrationDate, UserState state) {
        this.id = id;
        this.name = formatName(firstName,lastName);
        this.email = email;
        this.registrationDate = formatInstant(registrationDate);
        this.state = state;
    }

    private String formatName(String firstName, String lastName) {
        if (firstName == null && lastName == null) {
            return null;
        }
        if (firstName == null) {
            return lastName;
        }
        if (lastName == null) {
            return firstName;
        }
        return firstName + " " + lastName;
    }

    private String formatInstant(Instant instant) {
        if (instant == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd, HH.mm.ss")
                .withZone(ZoneId.systemDefault());
        return formatter.format(instant);
    }
}
