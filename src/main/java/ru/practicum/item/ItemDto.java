package ru.practicum.item;

import lombok.*;

import java.io.Serializable;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @ToString
public class ItemDto implements Serializable {
    private Long id;
    private Long userId;
    private String url;
    private Set<String> tags;
}