package work;/*13. Создать квадратный двумерный целочисленный массив (количество строк и столбцов одинаковое),
и с помощью цикла(-ов) заполнить его диагональные элементы единицами (можно только одну из диагоналей,
если обе сложно). Определить элементы одной из диагоналей можно по следующему принципу: индексы таких элементов равны,
то есть [0][0], [1][1], [2][2], ..., [n][n];*/

public class SquareTwoDimensionalIntegerArray {

    public static void main(String[] args) {
        int arraySize = 3;
        int[][] myArray = new int[arraySize][arraySize];
        for (int a = 0; a < arraySize; a++) {
            myArray[a][a] = 1;
        }

            System.out.println("Массив с диагональю");

            for (int row = 0; row < arraySize; row++) {
                for (int col = 0; col < arraySize; col++) {
                    System.out.print(myArray[row][col] + " ");
                }
                System.out.println();
            }
        }
    }

