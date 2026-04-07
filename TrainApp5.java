import java.util.LinkedHashSet;
import java.util.Set;

public class TrainApp5 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // LinkedHashSet to maintain order + uniqueness
        Set<String> trainFormation = new LinkedHashSet<>();

        // Adding bogies
        System.out.println("\nAdding bogies...");
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to add duplicate
        System.out.println("\nAdding duplicate bogie (Sleeper)...");
        boolean isAdded = trainFormation.add("Sleeper");

        if (!isAdded) {
            System.out.println("Duplicate bogie ignored: Sleeper");
        }

        // Display final formation
        System.out.println("\nFinal Train Formation (Insertion Order Preserved):");
        for (String bogie : trainFormation) {
            System.out.println(bogie);
        }
    }
}