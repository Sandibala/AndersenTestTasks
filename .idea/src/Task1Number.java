import java.util.Scanner;

public class Task1Number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the number: ");
        double n = in.nextDouble();
        if (n > 7) {
            System.out.println("Hello");
        }
        in.close();
  