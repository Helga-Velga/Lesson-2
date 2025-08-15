package work;/*5. Напишите метод, принимающий на вход два целых числа и проверяющий, что их сумма лежит в пределах от 10 до 20 (включительно)
, если да – вернуть true, в противном случае – false.*/

public class TwoIntegerNumbers {

    public static void main(String[] args) {
        System.out.println(thoIntegerNumber());
    }

    private static boolean thoIntegerNumber() {
        int a = 10;
        int b = 9;
        int sum = a + b;
        if (sum >= 10 && sum <= 20) {
            return true;
        } else/*(sum < 10 && sum > 20)*/{
            return false;}
    }
}
