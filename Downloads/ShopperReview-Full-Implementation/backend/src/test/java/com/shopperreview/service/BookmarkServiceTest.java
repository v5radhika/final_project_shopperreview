package com.shopperreview.service;

import com.shopperreview.entity.*;
import com.shopperreview.repository.*;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookmarkServiceTest {

    @Mock
    private BookmarkRepository bookmarkRepo;

    @Mock
    private UserRepository userRepo;

    @Mock
    private ReviewRepository reviewRepo;

    @InjectMocks
    private BookmarkService service;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddBookmark() {
        User u = new User("john", "j@e.com", "pass");
        Review r = new Review();

        when(userRepo.findById(1L)).thenReturn(Optional.of(u));
        when(reviewRepo.findById(1L)).thenReturn(Optional.of(r));
        when(bookmarkRepo.findByUserIdAndReviewId(1L, 1L)).thenReturn(Optional.empty());

        Bookmark b = new Bookmark(u, r, "good");
        when(bookmarkRepo.save(any())).thenReturn(b);

        Bookmark saved = service.addBookmark(1L, 1L, "good");

        assertNotNull(saved);
        assertEquals("good", saved.getNote());
    }

    @Test
    void testDeleteBookmark() {
        User u = new User("john", "j@e.com", "pass");
        Bookmark b = new Bookmark(u, new Review(), "note");

        // manually set ID on user and bookmark
        try {
            java.lang.reflect.Field f = User.class.getDeclaredField("id");
            f.setAccessible(true);
            f.set(u, 1L);

            f = Bookmark.class.getDeclaredField("id");
            f.setAccessible(true);
            f.set(b, 10L);
        } catch (Exception ignored) {}

        when(bookmarkRepo.findById(10L)).thenReturn(Optional.of(b));

        assertDoesNotThrow(() -> service.deleteBookmark(10L, 1L));
    }
}
