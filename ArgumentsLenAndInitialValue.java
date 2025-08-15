package work;/* 14. Написать метод, принимающий на вход два аргумента: len и initialValue, и возвращающий одномерный массив типа
int длиной len, каждая ячейка которого равна initialValue. */

public class ArgumentsLenAndInitialValue {
    public static int[] argumentsLenAndInitialValue(int arrayLength, int initialValue) {

        int[] theNewArray = new int[arrayLength];
        for (int a = 0; a < arrayLength; a++) {
            theNewArray[a] = initialValue;
        }
        return theNewArray;
    }
    public static void main(String[] args) {

        int length = 2;
        int value = 33;

        int[] secondArray = argumentsLenAndInitialValue(length, value);

        System.out.println("Новый массив:");

        for (int a = 0; a < secondArray.length; a++) {
            System.out.print(secondArray[a] + " ");
        }
        System.out.println();
    }
}