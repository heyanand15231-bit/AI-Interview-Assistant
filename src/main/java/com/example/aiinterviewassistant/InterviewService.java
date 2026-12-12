
package com.example.aiinterviewassistant;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class InterviewService {

    public List<String> getQuestions() {
        return Arrays.asList(
                "Tell me about yourself.",
                "What are your strengths?",
                "Why should we hire you?",
                "Where do you see yourself in 5 years?",
                "Why do you want this job?"
        );
    }

    public Map<String, Object> evaluateAnswer(String answer) {

        Map<String, Object> result = new HashMap<>();

        if (answer == null || answer.trim().isEmpty()) {
            result.put("score", 0);
            result.put("feedback", "Please provide an answer.");
            return result;
        }

        int score = 0;
        String text = answer.toLowerCase();

        if (text.length() > 30) score += 30;
        if (text.contains("experience")) score += 20;
        if (text.contains("skills")) score += 20;
        if (text.contains("team")) score += 15;
        if (text.contains("work")) score += 15;

        result.put("score", score);
        result.put("feedback",
                score >= 70 ? "Excellent answer!" :
                        score >= 40 ? "Good answer. Add more details." :
                                "Try to give a more detailed answer.");

        return result;
    }
}
