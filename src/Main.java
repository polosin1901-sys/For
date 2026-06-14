//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1 задача
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        // 2 задача
        for (int x = 10; x >= 1; x--) {
            System.out.println(x);
        }
        // 3 задача
        for (int y = 0; y <= 17; y = y + 2) {
            System.out.println(y);
        }
        // 4 задача
        for (int r = 10; r >= -10; r = r - 1) {
            System.out.println(r);
        }
        // 5 задача
        for (int year = 1904; year <= 2096; year = year + 4) {
            System.out.println(year + " год является високосным");
        }
        // 6 задача
        for (int w = 7; w <= 98; w = w + 7) {
            System.out.println(w);
        }
        // 7 задача
        for (int g = 1; g <= 512; g = g * 2) {
            System.out.println(g);
        }
        // 8 задача
        int capital = 29_000;
        int total = 0;
        for (int k = 1; k <= 12; k++) {
            total += capital;
            System.out.println("Месяц " + k + ", сумма накоплений равна " + total + " рублей");
        }
        // 9 задача
        int capital1 = 29_000;
        int total1 = 0;
        for (int s = 1; s <= 12; s++) {
            capital1 += capital1 / 100;
            total1 += capital1;
            System.out.println("Месяц " + s + ", сумма накоплений равна " + total1 + " рублей");
        }
        // 10 задача
        for (int i = 2, n = 1; n <= 10; n = n + 1) {
            System.out.println(i + " * " + n + " = " + (i * n));
        }
    }
}