import java.util.Scanner;
import java.util.SortedSet;
import java.util.TreeSet;

public class TrainApp4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // TreeSet maintains unique + sorted bogie IDs
        SortedSet<String> bogieIDs = new TreeSet<>();

        int choice;

        do {
            System.out.println("\n===== TRAIN CONSIST MANAGEMENT - UC4 =====");
            System.out.println("1. Add Bogie ID");
            System.out.println("2. View Ordered Bogie IDs");
            System.out.println("3. Search Bogie ID");
            System.out.println("4. Remove Bogie ID");
            System.out.println("5. Count Total Bogies");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Bogie ID to add: ");
                    String newID = sc.nextLine().toUpperCase();

                    if (bogieIDs.add(newID)) {
                        System.out.println("Bogie ID " + newID + " added successfully.");
                    } else {
                        System.out.println("Duplicate ID! Bogie ID already exists.");
                    }
                    break;

                case 2:
                    System.out.println("\nOrdered Unique Bogie IDs:");
                    if (bogieIDs.isEmpty()) {
                        System.out.println("No bogies added yet.");
                    } else {
                        for (String id : bogieIDs) {
                            System.out.println(id);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Bogie ID to search: ");
                    String searchID = sc.nextLine().toUpperCase();

                    if (bogieIDs.contains(searchID)) {
                        System.out.println("Bogie ID " + searchID + " is present in the train consist.");
                    } else {
                        System.out.println("Bogie ID " + searchID + " not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Bogie ID to remove: ");
                    String removeID = sc.nextLine().toUpperCase();

                    if (bogieIDs.remove(removeID)) {
                        System.out.println("Bogie ID " + removeID + " removed successfully.");
                    } else {
                        System.out.println("Bogie ID not found.");
                    }
                    break;

                case 5:
                    System.out.println("Total number of bogies: " + bogieIDs.size());
                    break;

                case 6:
                    System.out.println("Exiting Train Consist Management App...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}