package com.kylehoehns.bookmarks.domain;

import java.util.List;
import java.util.Optional;

public interface BookmarkRepository {

    Bookmark save(Bookmark bookmark);

    Optional<Bookmark> findById(long id);

    List<Bookmark> findAll();
}
