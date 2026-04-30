/*
Problem Statement:
Implement an Expert system using PROLOG for Animal identification.

Description:
- Identify an animal based on observable attributes.
- Use rule-based matching over a small knowledge base.

Goal:
- Classify animals such as lion, eagle, and shark by features.

Explanation:
1. Define animals by attribute sets.
2. Match input features against the knowledge base.
3. Return the most specific animal match.
*/

import java.util.*;

public class AnimalIdentificationExpertSystem {
    static Map<String, Set<String>> animals = new HashMap<>();

    static void initialize() {
        animals.put("lion", Set.of("mammal", "carnivore", "land", "four-legged"));
        animals.put("eagle", Set.of("bird", "flies", "carnivore", "feathers"));
        animals.put("shark", Set.of("fish", "swims", "carnivore", "fins"));
    }

    static String identify(Set<String> features) {
        for (var entry : animals.entrySet()) {
            if (features.containsAll(entry.getValue())) {
                return entry.getKey();
            }
        }
        return "unknown animal";
    }

    public static void main(String[] args) {
        initialize();
        Set<String> query = Set.of("bird", "flies", "carnivore", "feathers");
        System.out.println("Identified animal: " + identify(query));
    }
}

/*
Expected Output:
Identified animal: eagle
*/