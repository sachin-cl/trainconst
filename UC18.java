public class UC18 {
    public static void main(String[] args) {
        String[] bogieIds = {"B101", "B205", "B309", "B450"};
        String key = "B309";
        boolean found = false;

        for (String id : bogieIds) {
            if (id.equals(key)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Bogie Found");
        } else {
            System.out.println("Bogie Not Found");
        }
    }
}