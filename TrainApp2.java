import java.util.ArrayList;
import java.util.List;

class PassengerBogie {
    String type;
    int seatCapacity;

    PassengerBogie(String type, int seatCapacity) {
        this.type = type;
        this.seatCapacity = seatCapacity;
    }

    @Override
    public String toString() {
        return type + " (Seats: " + seatCapacity + ")";
    }
}

public class TrainApp2 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Initialize empty list
        List<PassengerBogie> bogies = new ArrayList<>();

        // Initial count
        System.out.println("Initial bogie count: " + bogies.size());

        // Add passenger bogies
        bogies.add(new PassengerBogie("Sleeper", 72));
        bogies.add(new PassengerBogie("AC Chair", 60));
        bogies.add(new PassengerBogie("First Class", 40));

        System.out.println("\nAfter adding bogies:");
        displayBogies(bogies);

        // Remove a bogie (removes AC Chair)
        bogies.remove(1);

        System.out.println("\nAfter removing a bogie:");
        displayBogies(bogies);

        // Check if a bogie exists
        PassengerBogie checkBogie = bogies.get(0);
        System.out.println("\nDoes bogie exist? " + bogies.contains(checkBogie));
    }

    // Method to display bogies
    public static void displayBogies(List<PassengerBogie> bogies) {
        System.out.println("Total bogies: " + bogies.size());
        for (PassengerBogie b : bogies) {
            System.out.println(b);
        }
    }
}