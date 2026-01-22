package app;

import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int[] arr = new int[20];
        Random random = new Random();


        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(201) - 100;
        }


        System.out.print("Елементи масиву: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int sumNegative = 0;
        int evenCount = 0;
        int oddCount = 0;

        int min = arr[0];
        int max = arr[0];
        int minIndex = 0;
        int maxIndex = 0;

        int firstNegativeIndex = -1;


        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < 0) {
                sumNegative += arr[i];
                if (firstNegativeIndex == -1) {
                    firstNegativeIndex = i;
                }
            }

            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }

            if (arr[i] > max) {
                max = arr[i];
                maxIndex = i;
            }
        }

        System.out.println("Сума від'ємних чисел: " + sumNegative);
        System.out.println("Кількість парних чисел: " + evenCount);
        System.out.println("Кількість непарних чисел: " + oddCount);
        System.out.println("Найменший елемент: " + min + " (з індексом " + minIndex + ")");
        System.out.println("Найбільший елемент: " + max + " (з індексом " + maxIndex + ")");


        if (firstNegativeIndex == -1 || firstNegativeIndex == arr.length - 1) {
            System.out.println("Від'ємних чисел немає або після нього немає елементів");
        } else {
            int sum = 0;
            int count = 0;

            for (int i = firstNegativeIndex + 1; i < arr.length; i++) {
                sum += arr[i];
                count++;
            }

            double average = (double) sum / count;
            System.out.println(
                    "Середнє арифметичне чисел після першого від'ємного числа: " + average
            );
        }
    }
}
