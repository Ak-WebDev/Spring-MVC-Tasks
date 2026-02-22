package com.example.feedbackApplication;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FeedbackController {

    private final FeedbackRepository feedbackRepository;

    public  FeedbackController(FeedbackRepository feedbackRepository) {
        this.feedbackRepository = feedbackRepository;
    }

    @GetMapping("/api/feedback")
    public String feedbackForm() {
        return "feedback";
    }

    @PostMapping("/api/saveFeedback")
    @ResponseBody
    public String saveFeedback(Feedback feedback) {
        feedbackRepository.save(feedback);
        return "feedback saved";
    }
}
