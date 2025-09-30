import java.util.*;

public class Main {
    // Метод для поиска пар индексов
    public static List<int[]> findPairs(int[] arr, int X) {
        List<int[]> result = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == X) {
                    result.add(new int[]{i, j});
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15, 3, 6};
        int X = 9;

        List<int[]> pairs = findPairs(numbers, X);
        for (int[] pair : pairs) {
            System.out.println("Индексы: " + pair[0] + " и " + pair[1]);
        }
    }
}
