import java.time.Duration;
import java.time.LocalTime;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void bubbleSort(int[] arr, boolean ascending) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (ascending) {

                    if (arr[j] > arr[j + 1]) {

                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }

                } else {

                    if (arr[j] < arr[j + 1]) {

                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }
    }

    public static void insertionSort(int[] arr) {

        for (int i = 1; i < arr.length; i++) {

            int current = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > current) {

                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = current;
        }
    }

    public static void selectionSort(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {

            int min = i;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[j] < arr[min]) {
                    min = j;
                }
            }

            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }

    public static void printArray(int[] arr) {

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();

        System.out.print("Введіть мінімальне значення: ");
        int min = scanner.nextInt();

        System.out.print("Введіть максимальне значення: ");
        int max = scanner.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(max - min + 1) + min;
        }

        System.out.println("\nПочатковий масив:");
        printArray(numbers);

        int[] insertionArray = numbers.clone();
        int[] selectionArray = numbers.clone();

        LocalTime start1 = LocalTime.now();

        insertionSort(insertionArray);

        LocalTime end1 = LocalTime.now();

        Duration duration1 = Duration.between(start1, end1);

        LocalTime start2 = LocalTime.now();

        selectionSort(selectionArray);

        LocalTime end2 = LocalTime.now();

        Duration duration2 = Duration.between(start2, end2);

        System.out.println("\nМасив після сортування вставками:");
        printArray(insertionArray);

        System.out.println("Час сортування:");
        System.out.println(duration1.toMillis() + " мс");
        System.out.println(duration1.toNanos() + " нс");

        System.out.println("\nМасив після сортування вибіркою:");
        printArray(selectionArray);

        System.out.println("Час сортування:");
        System.out.println(duration2.toMillis() + " мс");
        System.out.println(duration2.toNanos() + " нс");

        scanner.close();
    }
}