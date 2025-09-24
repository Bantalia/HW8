
public class Main {
    public static void main(String[] args) {
        // Задача 1
        System.out.println("задача 1");
        for (int i = 1; i < 11; i = i + 1) {
            System.out.println("Итерация цикла " + i);
        }
        // Задача 2
        System.out.println("задача 2");
        for (int i = 10; i >= 1; i = i - 1) {
            System.out.println("Итерация цикла " + i);
        }
        // Задача 3
        System.out.println("задача 3");
        for (int i = 0; i < 17; i = i + 2) {
            System.out.println("Итерация цикла " + i);
        }
        // Задача 4
        System.out.println("задача 4");
        for (int i = 10; i >= -10; i = i - 1) {
            System.out.println("Итерация цикла " + i);
        }
        // Задача 5
        System.out.println("задача 5");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " год является високосным");
        }
        // Задача 6
        System.out.println("задача 6");
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.print(i + " ");
        }
        // Задача 7
        System.out.println(" ");
        System.out.println("задача 7 ");
        for (int i = 1; i <= 521; i = i * 2) {
            System.out.print(i + " ");
        }
        // Задача 8
        System.out.println(" ");
        System.out.println("задача 8");
        int savings = 29000;
        int sum = 0;
        for (int month = 1; month <= 12; month++) {
            sum = sum + savings;
            System.out.println("Месяц " + month + "сумма накоплений равна " + sum + " рублей");
        }
        //Задача 9
        System.out.println("задача 9");
        int savingsOne = 29000;
        double sumPercent = 0;
        for (int month = 1; month <= 12; month++) {
            sumPercent = sumPercent * 1.01;
            sumPercent = sumPercent + savingsOne;
            System.out.println("Месяц " + month + " сумма накоплений равна " + sumPercent + " рублей");
        }
        //Задача 10
        System.out.println("задача 10");
        int namber = 2;
        for (int i = 1; i <= 10; i++) {
            System.out.println(namber + "*" + i + "=" + namber * i);

        }
    }
}
