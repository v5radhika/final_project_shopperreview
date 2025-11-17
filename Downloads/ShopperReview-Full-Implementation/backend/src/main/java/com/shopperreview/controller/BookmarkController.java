package com.shopperreview.controller;

import com.shopperreview.entity.User;
import com.shopperreview.security.JwtUtil;
import com.shopperreview.service.BookmarkService;
import com.shopperreview.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/api/bookmarks")
public class BookmarkController {

    private final BookmarkService bookmarkService;
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public BookmarkController(BookmarkService bookmarkService,
                              UserService userService,
                              JwtUtil jwtUtil) {
        this.bookmarkService = bookmarkService;
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    private Long getUserIdFromToken(String token) {
        String username = jwtUtil.getUsernameFromToken(token);
        User user = userService.findByUsername(username);
        if (user == null) throw new IllegalArgumentException("Invalid token: user not found");
        return user.getId();
    }

    @GetMapping
    public ResponseEntity<?> list(@RequestHeader("Authorization") String authHeader) {
        try {
            Long userId = getUserIdFromToken(authHeader.substring(7));
            return ResponseEntity.ok(bookmarkService.getBookmarksForUser(userId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Something went wrong"));
        }
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestHeader("Authorization") String authHeader,
                                 @RequestBody Map<String, String> body) {
        try {
            Long userId = getUserIdFromToken(authHeader.substring(7));
            Long reviewId = Long.parseLong(body.get("reviewId"));
            String note = body.get("note");
            return ResponseEntity.ok(bookmarkService.addBookmark(userId, reviewId, note));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Something went wrong"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@RequestHeader("Authorization") String authHeader,
                                    @PathVariable Long id) {
        try {
            Long userId = getUserIdFromToken(authHeader.substring(7));
            bookmarkService.deleteBookmark(id, userId);
            return ResponseEntity.ok(Map.of("message", "Bookmark deleted"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        } catch (SecurityException e) {
            return ResponseEntity.status(403).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", "Something went wrong"));
        }
    }
}
