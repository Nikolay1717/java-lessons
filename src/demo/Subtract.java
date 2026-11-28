package demo;

public class Subtract extends BinaryOperation {
    public Subtract() {
        super("-");
    }
    
    public double apply(double left, double right) {
        return left - right;
    }
}
