/*
Problem Statement:
Implement an Expert system using PROLOG for Sentiment Analysis.

Description:
- Classify text as positive, negative, or neutral.
- Use rule-based keyword matching.

Goal:
- Determine sentiment of a short sentence.

Explanation:
1. Define positive and negative word lists.
2. Score text based on keyword presence.
3. Return the sentiment label.
*/

import java.util.*;

public class SentimentAnalysisExpertSystem {
    static Set<String> positiveWords = Set.of("good", "great", "happy", "excellent", "love");
    static Set<String> negativeWords = Set.of("bad", "sad", "terrible", "hate", "angry");

    static String classify(String sentence) {
        int score = 0;
        String[] tokens = sentence.toLowerCase().split("\\W+");
        for (String token : tokens) {
            if (positiveWords.contains(token)) score++;
            if (negativeWords.contains(token)) score--;
        }
        if (score > 0) return "positive";
        if (score < 0) return "negative";
        return "neutral";
    }

    public static void main(String[] args) {
        String text = "I love this excellent product";
        System.out.println("Sentiment: " + classify(text));
    }
}

/*
Expected Output:
Sentiment: positive
*/