import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class PassengerBogie {
    String id;
    String type;
    int seatCapacity;

    PassengerBogie(String id, String type, int seatCapacity) {
        this.id = id;
        this.type = type;
        this.seatCapacity = seatCapacity;
    }

    @Override
    public String toString() {
        return id + " - " + type + " (Seats: " + seatCapacity + ")";
    }
}

public class TrainApp3 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // List to store bogies
        List<PassengerBogie> bogies = new ArrayList<>();

        // Set to track unique bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Add bogies
        addBogie(bogies, bogieIds, new PassengerBogie("BG101", "Sleeper", 72));
        addBogie(bogies, bogieIds, new PassengerBogie("BG102", "AC Chair", 60));
        addBogie(bogies, bogieIds, new PassengerBogie("BG103", "First Class", 40));

        // Attempt to add duplicate ID
        addBogie(bogies, bogieIds, new PassengerBogie("BG101", "Sleeper", 72));

        // Display bogies
        System.out.println("\nFinal Bogie List:");
        displayBogies(bogies);
    }

    // Method to add bogie with uniqueness check
    public static void addBogie(List<PassengerBogie> bogies, Set<String> bogieIds, PassengerBogie bogie) {
        if (bogieIds.contains(bogie.id)) {
            System.out.println("Duplicate ID not allowed: " + bogie.id);
        } else {
            bogies.add(bogie);
            bogieIds.add(bogie.id);
            System.out.println("Added bogie: " + bogie);
        }
    }

    // Display method
    public static void displayBogies(List<PassengerBogie> bogies) {
        System.out.println("Total bogies: " + bogies.size());
        for (PassengerBogie b : bogies) {
            System.out.println(b);
        }
    }
}