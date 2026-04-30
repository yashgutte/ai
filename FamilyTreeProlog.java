/*
Problem Statement:
Implement predicate logic using PROLOG for Family Tree.

Description:
- Represent family relationships using facts and rules.
- Use parent, male, female, sibling, and grandparent relations.

Goal:
- Query family relationships and print results.

Explanation:
1. Hardcode a family tree in facts.
2. Infer relationships such as father, mother, sibling, grandparent.
3. Query using simple Java rule evaluation.
*/

import java.util.*;

public class FamilyTreeProlog {
    static Map<String, String> gender = new HashMap<>();
    static List<String[]> parentFacts = new ArrayList<>();

    static void initialize() {
        gender.put("john", "male");
        gender.put("mary", "female");
        gender.put("peter", "male");
        gender.put("lucy", "female");
        gender.put("anna", "female");
        gender.put("mark", "male");

        parentFacts.add(new String[]{"john", "peter"});
        parentFacts.add(new String[]{"mary", "peter"});
        parentFacts.add(new String[]{"john", "lucy"});
        parentFacts.add(new String[]{"mary", "lucy"});
        parentFacts.add(new String[]{"peter", "anna"});
        parentFacts.add(new String[]{"lucy", "mark"});
    }

    static boolean parent(String a, String b) {
        return parentFacts.stream().anyMatch(f -> f[0].equals(a) && f[1].equals(b));
    }

    static boolean father(String a, String b) {
        return "male".equals(gender.get(a)) && parent(a, b);
    }

    static boolean mother(String a, String b) {
        return "female".equals(gender.get(a)) && parent(a, b);
    }

    static boolean sibling(String a, String b) {
        if (a.equals(b)) return false;
        return parentFacts.stream().anyMatch(f -> parent(f[0], a) && parent(f[0], b));
    }

    static boolean grandparent(String a, String b) {
        return parentFacts.stream().anyMatch(f -> parent(a, f[1]) && parent(f[1], b));
    }

    public static void main(String[] args) {
        initialize();
        System.out.println("Father of Peter: " + findParent("father", "peter"));
        System.out.println("Mother of Lucy: " + findParent("mother", "lucy"));
        System.out.println("Siblings of Peter: " + findSiblings("peter"));
        System.out.println("Grandparents of Anna: " + findGrandparents("anna"));
    }

    static String findParent(String relation, String child) {
        List<String> result = new ArrayList<>();
        for (String person : gender.keySet()) {
            if ("father".equals(relation) && father(person, child)) result.add(person);
            if ("mother".equals(relation) && mother(person, child)) result.add(person);
        }
        return result.toString();
    }

    static String findSiblings(String person) {
        List<String> result = new ArrayList<>();
        for (String other : gender.keySet()) {
            if (sibling(person, other)) result.add(other);
        }
        return result.toString();
    }

    static String findGrandparents(String person) {
        List<String> result = new ArrayList<>();
        for (String other : gender.keySet()) {
            if (grandparent(other, person)) result.add(other);
        }
        return result.toString();
    }
}

/*
Expected Output:
Father of Peter: [john]
Mother of Lucy: [mary]
Siblings of Peter: [lucy]
Grandparents of Anna: [john, mary]
*/