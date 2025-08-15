package work;/* 8. Напишите метод, которому в качестве аргументов передается строка и число, метод должен отпечатать в консоль
указанную строку, указанное количество раз; */

public class ArgumentStringNumber {

    public static void argumentStringNumber(String text, int count)
    {
        for (int a = 0; a < count; a++) {
            System.out.println(text);
        }
    }
    public static void main(String[] args) {
        argumentStringNumber("RowOne",  4);
        argumentStringNumber("RowTwo",  3);
        argumentStringNumber("RowThree", 2);
        argumentStringNumber("RowFour", 0);

    }
}
