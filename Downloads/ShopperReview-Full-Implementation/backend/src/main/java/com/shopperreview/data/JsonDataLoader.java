package com.shopperreview.data;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.shopperreview.entity.Review;
import com.shopperreview.service.ReviewService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Component
public class JsonDataLoader implements CommandLineRunner {

    private final ReviewService reviewService;

    public JsonDataLoader(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @Override
    public void run(String... args) throws Exception {
        InputStream inputStream = getClass().getResourceAsStream("/shopperreview.json");
        if (inputStream == null) {
            System.out.println("shopperreview.json not found in resources, skipping load.");
            return;
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        List<Review> reviews = Arrays.asList(mapper.readValue(inputStream, Review[].class));
        reviewService.saveAll(reviews);

        System.out.println("Reviews loaded successfully. Total: " + reviews.size());
    }
}
