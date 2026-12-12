
package com.example.aiinterviewassistant;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/interview")
@CrossOrigin(origins = "*")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to AI Interview Assistant!";
    }

    @GetMapping("/questions")
    public List<String> getQuestions() {
        return interviewService.getQuestions();
    }

    @PostMapping("/evaluate")
    public Map<String, Object> evaluateAnswer(
            @RequestBody String answer) {
        return interviewService.evaluateAnswer(answer);
    }
}
