package hage.jonathan.cardbuilder.controllers;

import hage.jonathan.cardbuilder.dto.ReviewDto;
import hage.jonathan.cardbuilder.services.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping("/review")
    public ResponseEntity<Void> postReview(@RequestBody ReviewDto reviewDto) {
        reviewService.processReview(reviewDto);
        return ResponseEntity.ok().build();
    }
}
