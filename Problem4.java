import java.util.HashMap;
import java.util.Map;

public class Problem4 {

    public static void main(String[] args) {

        // Given input list
        int[] numbers = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};

        // Dictionary to store result
        Map<Integer, Integer> result = new HashMap<>();

        // Count multiples from 1 to 9
        for (int i = 1; i <= 9; i++) {
            int count = 0;
            for (int num : numbers) {
                if (num % i == 0) {
                    count++;
                }
            }
            result.put(i, count);
        }

        // Print output in required format
        System.out.print("{");
        for (int i = 1; i <= 9; i++) {
            System.out.print(i + ": " + result.get(i));
            if (i < 9) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
