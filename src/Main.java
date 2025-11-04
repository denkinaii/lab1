/**
 * Клас, який представляє число Люка.
 */
class LucasNumber {
    private int index;
    private int value;


    public LucasNumber(int index, int value) {
        this.index = index;
        this.value = value;
    }

    public int getIndex() {
        return index;
    }

    public int getValue() {
        return value;
    }

    public boolean isSquare() {
        int sqrt = (int) Math.sqrt(value);
        return sqrt * sqrt == value; // sqrt == (int) sqrt
    }
}
/**
 * Головний клас програми.
 * Містить методи для обчислення чисел Люка та демонстрацію їх використання.
 */
public class Main {
    public static int lucasIter(int n) {
        if (n == 0) return 2;
        if (n == 1) return 1;

        int prev2 = 2; // L0
        int prev1 = 1; // L1
        int current = 0;

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }
    /**
     * Точка входу у програму.
     * Зчитує кількість чисел Люка з аргументів командного рядка
     * або з клавіатури, будує масив чисел Люка та виводить
     * інформацію про те, чи є кожне число квадратом.
     */
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int N = 0;

        // Введення через командний рядок або клавіатуру
        if (args.length > 0) {
            try {
                N = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Некоректний формат аргументу командного рядка.");
                return;
            }
        } else {
            System.out.print("Введіть кількість чисел Люка: ");
            try {
                N = sc.nextInt();
            } catch (java.util.InputMismatchException e) {
                System.out.println("Некоректне введення.");
                return;
            }
        }

        if (N < 0) {
            System.out.println("Кількість чисел не може бути від'ємною.");
            return;
        }

        LucasNumber[] numbers = new LucasNumber[N];

        // Заповнення масиву об'єктів LucasNumber
        for (int i = 0; i < N; i++) {
            int value = lucasIter(i);
            numbers[i] = new LucasNumber(i, value);
        }

        // Вивід результатів
        System.out.println("\nПерші " + N + " чисел Люка та інформація про квадрати:");
        for (LucasNumber num : numbers) {
            System.out.print("L" + num.getIndex() + " = " + num.getValue());
            if (num.isSquare()) {
                System.out.println(" - квадрат");
            } else {
                System.out.println(" - не квадрат");
            }
        }
    }
}
