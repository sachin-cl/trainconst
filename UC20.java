public class UC20 {
    public static void main(String[] args) {
        String[] bogies = {};

        if (bogies.length == 0) {
            throw new IllegalStateException("No bogies available for search");
        }

        String key = "B101";
        boolean found = false;

        for (String b : bogies) {
            if (b.equals(key)) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("Found");
        } else {
            System.out.println("Not Found");
        }
    }
}