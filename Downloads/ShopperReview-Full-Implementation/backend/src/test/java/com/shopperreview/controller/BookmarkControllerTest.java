package com.shopperreview.controller;

import com.shopperreview.entity.User;
import com.shopperreview.security.JwtUtil;
import com.shopperreview.service.BookmarkService;
import com.shopperreview.service.UserService;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookmarkControllerTest {

    @Mock
    private BookmarkService bookmarkService;

    @Mock
    private UserService userService;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private BookmarkController controller;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testListSuccess() {
        User u = new User("john", "j@e.com", "pass");
        u.setUsername("john");
        when(jwtUtil.getUsernameFromToken("abc")).thenReturn("john");
        when(userService.findByUsername("john")).thenReturn(u);
        when(bookmarkService.getBookmarksForUser(anyLong())).thenReturn(List.of());

        ResponseEntity<?> res = controller.list("Bearer abc");

        assertEquals(200, res.getStatusCodeValue());
    }

    @Test
    void testAddSuccess() {
        User u = new User("john", "j@e.com", "pass");
        when(jwtUtil.getUsernameFromToken("abc")).thenReturn("john");
        when(userService.findByUsername("john")).thenReturn(u);
        when(bookmarkService.addBookmark(anyLong(), anyLong(), anyString())).thenReturn(null);

        ResponseEntity<?> res = controller.add("Bearer abc",
                Map.of("reviewId", "1", "note", "good"));

        assertEquals(200, res.getStatusCodeValue());
    }

    @Test
    void testDeleteSuccess() {
        User u = new User("john", "j@e.com", "pass");
        when(jwtUtil.getUsernameFromToken("abc")).thenReturn("john");
        when(userService.findByUsername("john")).thenReturn(u);

        ResponseEntity<?> res = controller.delete("Bearer abc", 1L);

        assertEquals(200, res.getStatusCodeValue());
    }
}
