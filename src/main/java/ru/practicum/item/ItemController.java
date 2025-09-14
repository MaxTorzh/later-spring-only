package ru.practicum.item;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/items")
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public List<ItemDto> get(@RequestHeader("X-Later-User-id") long userId) {
        return itemService.getItems(userId).stream()
                .map(ItemDto::fromEntity)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ItemDto add(@RequestHeader("X-Later-User-id") Long userId,
                    @RequestBody ItemDto dto) {
        Item item = dto.toEntity(userId);
        Item savedItem = itemService.addNewItem(userId, item);
        return ItemDto.fromEntity(savedItem);
    }

    @DeleteMapping("/{itemId}")
    public void deleteItem(@RequestHeader("X-Later-User-id") long userId,
                           @PathVariable(name="itemId") long itemId) {
        itemService.deleteItem(userId, itemId);
    }
}
