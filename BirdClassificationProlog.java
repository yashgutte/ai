/*
Problem Statement:
Implement predicate logic using PROLOG for Bird classification.

Description:
- Classify birds based on features such as feathers, ability to fly, and habitat.
- Use rules to infer bird types.

Goal:
- Determine bird classification from attributes.

Explanation:
1. Use a small knowledge base of bird facts.
2. Infer bird species using rule conditions.
*/

import java.util.*;

public class BirdClassificationProlog {
    static Map<String, Set<String>> attributes = new HashMap<>();

    static void initialize() {
        attributes.put("sparrow", Set.of("feathers", "flies", "small", "land"));
        attributes.put("penguin", Set.of("feathers", "swims", "cannot fly", "water"));
        attributes.put("ostrich", Set.of("feathers", "cannot fly", "land"));
    }

    static String classify(Set<String> attrs) {
        for (var entry : attributes.entrySet()) {
            if (attrs.containsAll(entry.getValue())) {
                return entry.getKey();
            }
        }
        return "unknown bird";
    }

    public static void main(String[] args) {
        initialize();
        Set<String> query1 = Set.of("feathers", "flies", "small", "land");
        Set<String> query2 = Set.of("feathers", "swims", "cannot fly", "water");

        System.out.println("Bird 1 classification: " + classify(query1));
        System.out.println("Bird 2 classification: " + classify(query2));
    }
}

/*
Expected Output:
Bird 1 classification: sparrow
Bird 2 classification: penguin
*/