package com.kylehoehns.bookmarks.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.kylehoehns.bookmarks.domain.Bookmark;
import java.net.URI;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BookmarkServiceTest {

    private BookmarkService service;

    @BeforeEach
    void setUp() {
        service = new BookmarkService(new InMemoryBookmarkRepository());
    }

    @Test
    void assignsAnIdOnSave() {
        Bookmark saved = service.add("Stacked PRs", URI.create("https://gh.io/stacks"));
        assertThat(saved.id()).isNotNull();
    }

    @Test
    void trimsWhitespaceFromTheTitle() {
        Bookmark saved = service.add("  Stacked PRs  ", URI.create("https://gh.io/stacks"));
        assertThat(saved.title()).isEqualTo("Stacked PRs");
    }

    @Test
    void listsNewestFirst() {
        service.add("first", URI.create("https://example.com/1"));
        service.add("second", URI.create("https://example.com/2"));
        assertThat(service.list()).extracting(Bookmark::title).containsExactly("second", "first");
    }

    @Test
    void rejectsABlankTitle() {
        assertThatThrownBy(() -> service.add("  ", URI.create("https://example.com")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void findsNothingForAnUnknownId() {
        assertThat(service.find(404L)).isEmpty();
    }
}
