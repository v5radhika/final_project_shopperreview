package com.shopperreview.service;

import com.shopperreview.entity.Review;
import com.shopperreview.repository.ReviewRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.data.domain.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReviewServiceTest {

    @Mock
    private ReviewRepository repo;

    @InjectMocks
    private ReviewService service;

    @BeforeEach
    void init() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testListAll() {
        Page<Review> page = new PageImpl<>(List.of());
        when(repo.findAll(any(PageRequest.class))).thenReturn(page);

        assertEquals(page, service.listAll(0, 20));
    }

    @Test
    void testByCountry() {
        Page<Review> page = new PageImpl<>(List.of());
        when(repo.findByStoreLocationIgnoreCase(eq("US"), any(PageRequest.class)))
                .thenReturn(page);

        assertEquals(page, service.byCountry("US", 0, 20));
    }

    @Test
    void testFindById() {
        Review r = new Review();
        when(repo.findById(1L)).thenReturn(java.util.Optional.of(r));

        assertEquals(r, service.findById(1L));
    }
}
