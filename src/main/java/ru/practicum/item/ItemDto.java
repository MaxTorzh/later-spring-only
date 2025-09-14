package ru.practicum.item;

import lombok.*;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter @ToString
public class ItemDto {
    private Long id;
    private String url;
    private Set<String> tags;

    public static ItemDto fromEntity(Item item) {
        return new ItemDto(item.getId(), item.getUrl(), item.getTags());
    }

    public Item toEntity(Long userId) {
        Item item = new Item();
        item.setUrl(this.url);
        item.setTags(this.tags);
        item.setUserId(userId);
        return item;
    }
}