package com.shopperreview.controller;

import com.shopperreview.entity.Review;
import com.shopperreview.service.ReviewService;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReviewControllerTest {

    @Mock
    private ReviewService reviewService;

    @InjectMocks
    private ReviewController controller;

    @BeforeEach
    void open() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testListAll() {
        Page<Review> page = new PageImpl<>(List.of());
        when(reviewService.listAll(0, 20)).thenReturn(page);

        ResponseEntity<?> res = controller.list(0, 20, null, null);

        assertEquals(200, res.getStatusCodeValue());
    }

    @Test
    void testListByCountry() {
        Page<Review> page = new PageImpl<>(List.of());
        when(reviewService.byCountry("US", 0, 20)).thenReturn(page);

        ResponseEntity<?> res = controller.list(0, 20, "US", null);

        assertEquals(200, res.getStatusCodeValue());
    }

    @Test
    void testGetFound() {
        Review r = new Review();
        when(reviewService.findById(1L)).thenReturn(r);

        ResponseEntity<?> res = controller.get(1L);

        assertEquals(200, res.getStatusCodeValue());
    }

    @Test
    void testGetNotFound() {
        when(reviewService.findById(1L)).thenReturn(null);

        ResponseEntity<?> res = controller.get(1L);

        assertEquals(404, res.getStatusCodeValue());
    }
}
