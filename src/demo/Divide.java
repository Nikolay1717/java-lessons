package demo;

public class Divide extends BinaryOperation {
    public Divide() {
       super("/");
    }
    
    public double apply(double left, double right) {
        if (right == 0) {
            throw new IllegalArgumentException("На ноль делить нельзя");
        }
        return left / right;
    }
}
