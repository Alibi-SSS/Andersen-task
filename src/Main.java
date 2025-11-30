import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Task 1
        System.out.println("Enter the number: ");

        int number = scanner.nextInt();
        if (number > 7) {
            System.out.println("Hello");
        }

        //Task 2
        System.out.println("Enter the name: ");

        String name = scanner.next();

        if (name.equals("John")) {
            System.out.println("Hello, John");
        } else {
            System.out.println("There is no such name");
        }

        //Task 3
        System.out.println("Enter array size: ");

        int size = scanner.nextInt();
        int[] array = new int[size];

        System.out.println("Enter array elements: ");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }

        System.out.println("Elements divisible by 3:");
        for (int value : array) {
            if (value % 3 == 0) {
                System.out.println(value);
            }
        }
    }
}