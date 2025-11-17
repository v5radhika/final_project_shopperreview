package com.shopperreview.service;

import com.shopperreview.entity.Review;
import com.shopperreview.repository.ReviewRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    // List all reviews with pagination
    public Page<Review> listAll(int page, int size) {
        return reviewRepository.findAll(PageRequest.of(page, size));
    }

    // List reviews by store location (country) with pagination
    public Page<Review> byCountry(String country, int page, int size) {
        return reviewRepository.findByStoreLocationIgnoreCase(country, PageRequest.of(page, size));
    }

    // Find a review by ID
    public Review findById(Long id) {
        return reviewRepository.findById(id).orElse(null);
    }

    // Save all reviews from JSON
    public void saveAll(List<Review> reviews) {
        reviewRepository.saveAll(reviews);
    }
}
