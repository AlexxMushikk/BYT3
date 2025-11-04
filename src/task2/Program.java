package task2;

public class Program {
    public static void main(String[] args) {
        Calculator add = new Calculator(10, 5, '+');
        Calculator sub = new Calculator(10, 5, '-');
        Calculator mul = new Calculator(10, 5, '*');
        Calculator div = new Calculator(10, 5, '/');

        System.out.printf("10 + 5 = %.3f%n", add.evaluate());
        System.out.printf("10 - 5 = %.3f%n", sub.evaluate());
        System.out.printf("10 * 5 = %.3f%n", mul.evaluate());
        System.out.printf("10 / 5 = %.3f%n", div.evaluate());
    }
}
