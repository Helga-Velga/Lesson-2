package work;/*10. Задать целочисленный массив, состоящий из элементов 0 и 1. Например:
[ 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 ]. С помощью цикла и условия заменить 0 на 1, 1 на 0;*/

public class IntegerArray {

    public static void main(String[] args) {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        System.out.println("Исходный массив:");
        printArray(arr);

        invertArray(arr);

        System.out.println("\nЗамена:");
        printArray(arr);
    }

    public static void invertArray(int[] arr) {
        for (int a = 0; a < arr.length; a++) {
            if (arr[a] == 0) {
                arr[a] = 1;
            } else {
                arr[a] = 0;
            }
        }
    }

    public static void printArray(int[] arr) {
        for (int b = 0; b < arr.length; b++) {
            System.out.print(arr[b] + " ");
        }
    }
}

