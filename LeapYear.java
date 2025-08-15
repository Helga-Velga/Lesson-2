package work;/* 9. Напишите метод, который определяет, является ли год високосным, и возвращает boolean (високосный - true,
не високосный - false). Каждый 4-й год является високосным, кроме каждого 100-го, при этом каждый 400-й – високосный.*/

public class LeapYear {
        public static boolean leapYear(int year) {
            if (year % 400 == 0) {
                return true;
            } else if (year % 100 == 0) {
                return false;
            } else if (year % 4 == 0) {
                return true;
            } else {
                return false;
            }
        }
        public static void main(String[] args) {
            System.out.println(leapYear(1700));
            System.out.println(leapYear(1704));
            System.out.println(leapYear(2300));
            System.out.println(leapYear(2304));
            System.out.println(leapYear(1944));
            System.out.println(leapYear(2024));

        }
    }

