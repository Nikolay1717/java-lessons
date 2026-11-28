package demo;

public class Multiply extends BinaryOperation {
    public Multiply() {
        super("*");
    }
    
    public double apply(double left, double right) {
        return left * right;
    }
}
