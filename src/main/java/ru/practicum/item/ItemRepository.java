package ru.practicum.item;

import java.util.List;

public interface ItemRepository {

    List<Item> findUserId(long userId);

    Item save(Item item);

    void deleteByUserIdAndItemId(long userId, long itemId);
}
