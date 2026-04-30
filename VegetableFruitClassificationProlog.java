/*
Problem Statement:
Implement predicate logic using PROLOG for Vegetable/Fruit Classification.

Description:
- Classify items as fruit or vegetable based on botanical traits.
- Use rules for seed-bearing and plant part.

Goal:
- Determine whether items are fruits or vegetables.

Explanation:
1. Use simple attribute rules.
2. Match each item against fruit and vegetable conditions.
*/

import java.util.*;

public class VegetableFruitClassificationProlog {
    static Map<String, Set<String>> properties = new HashMap<>();

    static void initialize() {
        properties.put("apple", Set.of("seed", "sweet", "flesh"));
        properties.put("tomato", Set.of("seed", "flesh", "vegetable-like"));
        properties.put("carrot", Set.of("root", "crunchy", "vegetable"));
    }

    static String classify(String item) {
        Set<String> attrs = properties.getOrDefault(item, Collections.emptySet());
        if (attrs.contains("seed") && attrs.contains("flesh")) return "fruit";
        if (attrs.contains("root") || attrs.contains("vegetable")) return "vegetable";
        return "unknown";
    }

    public static void main(String[] args) {
        initialize();
        System.out.println("apple is " + classify("apple"));
        System.out.println("tomato is " + classify("tomato"));
        System.out.println("carrot is " + classify("carrot"));
    }
}

/*
Expected Output:
apple is fruit
tomato is fruit
carrot is vegetable
*/