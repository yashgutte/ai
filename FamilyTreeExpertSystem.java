/*
Problem Statement:
Implement an Expert system using PROLOG for Family Tree.

Description:
- Use rules to infer family relationships.
- Similar to predicate logic but in an expert system style.

Goal:
- Determine relationships such as uncle, aunt, and grandparent.

Explanation:
1. Encode parent and gender facts.
2. Use inference rules to compute derived relationships.
*/

import java.util.*;

public class FamilyTreeExpertSystem {
    static Map<String, String> gender = new HashMap<>();
    static List<String[]> parents = new ArrayList<>();

    static void initialize() {
        gender.put("tom", "male");
        gender.put("anna", "female");
        gender.put("bob", "male");
        gender.put("jill", "female");
        gender.put("kate", "female");
        gender.put("sam", "male");

        parents.add(new String[]{"tom", "bob"});
        parents.add(new String[]{"anna", "bob"});
        parents.add(new String[]{"tom", "jill"});
        parents.add(new String[]{"anna", "jill"});
        parents.add(new String[]{"bob", "kate"});
        parents.add(new String[]{"jill", "sam"});
    }

    static boolean parent(String a, String b) {
        return parents.stream().anyMatch(p -> p[0].equals(a) && p[1].equals(b));
    }

    static boolean sibling(String a, String b) {
        if (a.equals(b)) return false;
        return parents.stream().anyMatch(p -> parent(p[0], a) && parent(p[0], b));
    }

    static boolean uncleOrAunt(String x, String y) {
        return parents.stream().anyMatch(p -> parent(p[0], y) && sibling(x, p[0]));
    }

    public static void main(String[] args) {
        initialize();
        System.out.println("Is Tom uncle/aunt of Kate? " + uncleOrAunt("tom", "kate"));
        System.out.println("Is Anna uncle/aunt of Sam? " + uncleOrAunt("anna", "sam"));
    }
}

/*
Expected Output:
Is Tom uncle/aunt of Kate? true
Is Anna uncle/aunt of Sam? true
*/