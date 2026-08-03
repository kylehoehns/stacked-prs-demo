package com.kylehoehns.bookmarks.service;

import com.kylehoehns.bookmarks.domain.Bookmark;
import com.kylehoehns.bookmarks.domain.BookmarkRepository;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class BookmarkService {

    private final BookmarkRepository repository;

    BookmarkService(BookmarkRepository repository) {
        this.repository = repository;
    }

    public Bookmark add(String title, URI url) {
        return repository.save(Bookmark.unsaved(title.strip(), url));
    }

    public Optional<Bookmark> find(long id) {
        return repository.findById(id);
    }

    /** Newest first. */
    public List<Bookmark> list() {
        return repository.findAll();
    }
}
