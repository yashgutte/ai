/*
Problem Statement:
Implement an Expert system using PROLOG for Skillset-Job matching.

Description:
- Match candidate skills to job roles.
- Use rule-based inference to select suitable jobs.

Goal:
- Recommend jobs based on a candidate's skillset.

Explanation:
1. Define job roles with required skills.
2. Compare the candidate's skills to each job's requirements.
3. Recommend all matching job roles.
*/

import java.util.*;

public class SkillsetJobMatchingExpertSystem {
    static Map<String, Set<String>> jobs = new HashMap<>();

    static void initialize() {
        jobs.put("Software Developer", Set.of("java", "data structures", "algorithms"));
        jobs.put("Web Developer", Set.of("html", "css", "javascript"));
        jobs.put("Data Analyst", Set.of("python", "sql", "statistics"));
    }

    static List<String> recommend(Set<String> skills) {
        List<String> result = new ArrayList<>();
        for (var entry : jobs.entrySet()) {
            if (skills.containsAll(entry.getValue())) {
                result.add(entry.getKey());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Set<String> candidateSkills = Set.of("java", "data structures", "algorithms", "sql");
        System.out.println("Recommended jobs: " + recommend(candidateSkills));
    }
}

/*
Expected Output:
Recommended jobs: [Software Developer]
*/