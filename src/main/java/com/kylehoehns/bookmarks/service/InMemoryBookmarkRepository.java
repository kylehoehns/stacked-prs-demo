package com.kylehoehns.bookmarks.service;

import com.kylehoehns.bookmarks.domain.Bookmark;
import com.kylehoehns.bookmarks.domain.BookmarkRepository;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
class InMemoryBookmarkRepository implements BookmarkRepository {

    private final Map<Long, Bookmark> store = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();

    @Override
    public Bookmark save(Bookmark bookmark) {
        long id = bookmark.id() == null ? ids.incrementAndGet() : bookmark.id();
        Bookmark saved = new Bookmark(id, bookmark.title(), bookmark.url(), bookmark.savedAt());
        store.put(id, saved);
        return saved;
    }

    @Override
    public Optional<Bookmark> findById(long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Bookmark> findAll() {
        return store.values().stream()
                .sorted((a, b) -> b.savedAt().compareTo(a.savedAt()))
                .toList();
    }
}
