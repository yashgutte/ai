/*
Problem Statement:
Implement an Expert system using PROLOG for Disease classification.

Description:
- Identify diseases from symptoms using rule-based inference.
- Example diseases: influenza, cold, allergy.

Goal:
- Recommend likely disease based on symptom set.

Explanation:
1. Encode symptoms for each disease.
2. Match input symptom sets to disease rules.
*/

import java.util.*;

public class DiseaseClassificationExpertSystem {
    static Map<String, Set<String>> diseases = new HashMap<>();

    static void initialize() {
        diseases.put("influenza", Set.of("fever", "cough", "body ache", "fatigue"));
        diseases.put("cold", Set.of("sneeze", "cough", "runny nose", "mild fever"));
        diseases.put("allergy", Set.of("sneeze", "itchy eyes", "runny nose", "no fever"));
    }

    static String diagnose(Set<String> symptoms) {
        for (var entry : diseases.entrySet()) {
            if (symptoms.containsAll(entry.getValue())) {
                return entry.getKey();
            }
        }
        return "unknown condition";
    }

    public static void main(String[] args) {
        initialize();
        Set<String> patient = Set.of("sneeze", "cough", "runny nose", "mild fever");
        System.out.println("Diagnosis: " + diagnose(patient));
    }
}

/*
Expected Output:
Diagnosis: cold
*/