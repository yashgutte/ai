/*
Problem Statement:
Implement predicate logic using PROLOG for Vehicle Classification.

Description:
- Classify vehicles based on attributes like wheels, fuel type, and usage.
- Use rules to identify vehicle categories.

Goal:
- Infer whether a vehicle is a car, bike, truck, or bus.

Explanation:
1. Encode vehicle attributes in a knowledge base.
2. Apply rules to determine the vehicle category.
*/

import java.util.*;

public class VehicleClassificationProlog {
    static class Vehicle {
        String name;
        Set<String> attrs;
        Vehicle(String name, Set<String> attrs) {
            this.name = name;
            this.attrs = attrs;
        }
    }

    static String classify(Vehicle v) {
        if (v.attrs.containsAll(Set.of("4 wheels", "engine", "passenger"))) return "car";
        if (v.attrs.containsAll(Set.of("2 wheels", "engine"))) return "bike";
        if (v.attrs.containsAll(Set.of("6 wheels", "cargo"))) return "truck";
        if (v.attrs.containsAll(Set.of("4 wheels", "engine", "public transport"))) return "bus";
        return "unknown vehicle";
    }

    public static void main(String[] args) {
        Vehicle v1 = new Vehicle("V1", Set.of("4 wheels", "engine", "passenger"));
        Vehicle v2 = new Vehicle("V2", Set.of("2 wheels", "engine"));

        System.out.println(v1.name + " is " + classify(v1));
        System.out.println(v2.name + " is " + classify(v2));
    }
}

/*
Expected Output:
V1 is car
V2 is bike
*/