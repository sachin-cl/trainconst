import java.util.Arrays;

public class UC17 {
    public static void main(String[] args) {
        String[] bogies = {"Sleeper", "AC", "General", "ChairCar"};

        Arrays.sort(bogies);

        for (String b : bogies) {
            System.out.println(b);
        }
    }
}