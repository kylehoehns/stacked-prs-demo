package com.kylehoehns.bookmarks.web;

import com.kylehoehns.bookmarks.domain.Bookmark;
import com.kylehoehns.bookmarks.service.BookmarkService;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookmarks")
class BookmarkController {

    private final BookmarkService service;

    BookmarkController(BookmarkService service) {
        this.service = service;
    }

    record NewBookmark(String title, URI url) {}

    @GetMapping
    List<Bookmark> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    ResponseEntity<Bookmark> get(@PathVariable long id) {
        return service.find(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    ResponseEntity<Bookmark> add(@RequestBody NewBookmark request) {
        Bookmark saved = service.add(request.title(), request.url());
        return ResponseEntity.created(URI.create("/bookmarks/" + saved.id())).body(saved);
    }
}
