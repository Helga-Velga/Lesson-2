package work;/* 6. Напишите метод, которому в качестве параметра передается целое число, метод должен напечатать в консоль,
положительное ли число передали или отрицательное. Замечание: ноль считаем положительным числом. */

public class PositiveNegativeNumber {

    public static void main(String[] args) {
        positiveNegativeNumber(100);
        positiveNegativeNumber(-100);
        positiveNegativeNumber(0);

    }
    public static void positiveNegativeNumber(int number) {
        if (number >= 0) {
            System.out.println(number + " positive"); }
        else {
            System.out.println( number + " negative"); }
    }
}


