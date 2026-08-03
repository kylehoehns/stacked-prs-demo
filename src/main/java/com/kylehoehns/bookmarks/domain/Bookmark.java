package com.kylehoehns.bookmarks.domain;

import java.net.URI;
import java.time.Instant;

/** A saved link. {@code id} is assigned by the repository on save. */
public record Bookmark(Long id, String title, URI url, Instant savedAt) {

    public Bookmark {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title is required");
        }
        if (url == null) {
            throw new IllegalArgumentException("url is required");
        }
    }

    /** A bookmark that has not been saved yet. */
    public static Bookmark unsaved(String title, URI url) {
        return new Bookmark(null, title, url, Instant.now());
    }
}
