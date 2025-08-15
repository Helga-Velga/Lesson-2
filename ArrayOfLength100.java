package work;/*11. Задать пустой целочисленный массив длиной 100. С помощью цикла заполнить его значениями 1 2 3 4 5 6 7 8 ... 100; */

public class ArrayOfLength100 {

    public static void main(String[] args) {
        int[] arr = new int[100];
        for (int a = 0; a < arr.length; a++) {
            arr[a] = a + 1;
        }
        System.out.println("Массив заполнен:");
        printArray(arr);
    }
    public static void printArray(int[] arr) {
        for (int a = 0; a < arr.length; a++) {
            System.out.print(arr[a] + " ");
        }
        System.out.println();
    }
}

