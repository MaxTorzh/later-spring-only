package ru.practicum.item;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter @Setter
public class ItemCountByUser {
    private Long userId;
    private Long count;
}
