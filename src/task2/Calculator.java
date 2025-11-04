package task2;

public record Calculator(double a, double b, char operation) {
    public Calculator(double a, double b, char operation) {
        this.a = a;
        this.b = b;
        this.operation = operation;
        validateOperator(operation);
        if (operation == '/' && b == 0.0) {
            throw new IllegalArgumentException("Division by zero");
        }
    }

    public double evaluate() {
        return switch (operation) {
            case '+' -> a + b;
            case '-' -> a - b;
            case '*' -> a * b;
            case '/' -> a / b;
            default -> throw new IllegalStateException("Unexpected operator: " + operation);
        };
    }

    private static void validateOperator(char operation) {
        if (operation != '+' && operation != '-' && operation != '*' && operation != '/') {
            throw new IllegalArgumentException("Invalid operator: " + operation);
        }
    }
}
