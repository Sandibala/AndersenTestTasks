import java.util.Scanner;

public class Task3Array {
    public static void run(Scanner sc) {
        System.out.print("Введите числа через пробел: ");
        String[] parts = sc.nextLine().trim().split("\\s+");

        int[] array = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            array[i] = Integer.parseInt(parts[i]);
        }

        System.out.print("Кратные 3: ");
        boolean found = false;
        for (int n : array) {
            if (n % 3 == 0) {
                System.out.print(n + " ");
                found = true;
            }
        }
        if (!found) {
            System.out.print("нет таких элементов");
        }
        System.out.println();
    }
}
