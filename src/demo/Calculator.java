package demo;

public class Calculator {

    private int operations;
    private String name;

    public Calculator(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }

    public int operations() {
        return operations;
    }

    public int add(int left, int right) {
        operations++;
        return left + right;
    }

    public int multiply(int left, int right) {
        operations++;
        return left * right;
    }

    public int subtract(int left, int right) {
        operations++;
        return left - right;
    }

    public double divide(double left, double right) {
        if (right == 0) {
            throw new IllegalArgumentException("Делить на ноль нельзя");
        }
        operations++;
        return left / right;
    }

}
