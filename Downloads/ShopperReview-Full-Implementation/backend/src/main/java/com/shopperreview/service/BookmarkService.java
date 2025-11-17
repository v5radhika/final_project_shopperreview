package com.shopperreview.service;

import com.shopperreview.entity.Bookmark;
import com.shopperreview.entity.Review;
import com.shopperreview.entity.User;
import com.shopperreview.repository.BookmarkRepository;
import com.shopperreview.repository.ReviewRepository;
import com.shopperreview.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookmarkService {

    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final ReviewRepository reviewRepository;

    public BookmarkService(BookmarkRepository bookmarkRepository,
                           UserRepository userRepository,
                           ReviewRepository reviewRepository) {
        this.bookmarkRepository = bookmarkRepository;
        this.userRepository = userRepository;
        this.reviewRepository = reviewRepository;
    }

    public Bookmark addBookmark(Long userId, Long reviewId, String note) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new IllegalArgumentException("Review not found"));
        bookmarkRepository.findByUserIdAndReviewId(userId, reviewId)
                .ifPresent(b -> {
                    throw new IllegalArgumentException("This review is already bookmarked. You can view it in your Bookmarks page.");
                });

        Bookmark bookmark = new Bookmark(user, review, note);
        return bookmarkRepository.save(bookmark);
    }

    public List<Bookmark> getBookmarksForUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        return bookmarkRepository.findByUser(user);
    }

    public void deleteBookmark(Long id, Long userId) {
        Bookmark b = bookmarkRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Bookmark not found"));
        if (!b.getUser().getId().equals(userId))
            throw new SecurityException("Not allowed");
        bookmarkRepository.delete(b);
    }
}
