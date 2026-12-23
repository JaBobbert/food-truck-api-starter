package com.pluralsight.foodtruck.service;

import com.pluralsight.foodtruck.models.Review;
import com.pluralsight.foodtruck.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public List<Review> getAll(Integer truckId){
        if (truckId == null){
            return reviewRepository.findAll();
        }
        return reviewRepository.findByTruckId(truckId);
    }

    public Review getById(int id){
        return reviewRepository.findById(id).orElse(null);
    }

    public Review create(int userId, Review review){
        review.setReviewId(0);
        review.setUserId(userId);
        return  reviewRepository.save(review);
    }
}
