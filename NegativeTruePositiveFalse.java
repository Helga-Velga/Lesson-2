package work;/* 7. Напишите метод, которому в качестве параметра передается целое число. Метод должен вернуть true, если число отрицательное, и вернуть false если положительное.
Замечание: ноль считаем положительным числом.*/

public class NegativeTruePositiveFalse {

    public static boolean negativeTruePositiveFalse(int number) {
        if (number >= 0) {
            return false;
        } else {
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println(negativeTruePositiveFalse(1));   // Вывод: false
        System.out.println(negativeTruePositiveFalse(0));  // Вывод: true
        System.out.println(negativeTruePositiveFalse(-1));   // Вывод: false
    }
}