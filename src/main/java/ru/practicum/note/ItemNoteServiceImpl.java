package ru.practicum.note;

import java.util.List;

public class ItemNoteServiceImpl implements ItemNoteService {
    @Override
    public ItemNoteDto addNewItemNote(long userId, ItemNoteDto itemNoteDto) {
        return null;
    }

    @Override
    public List<ItemNoteDto> searchNotesByUrl(String url, Long userId) {
        return List.of();
    }

    @Override
    public List<ItemNoteDto> searchNotesByTag(long userId, String tag) {
        return List.of();
    }

    @Override
    public List<ItemNoteDto> listAllItemsWithNotes(long userId, int from, int size) {
        return List.of();
    }
}
