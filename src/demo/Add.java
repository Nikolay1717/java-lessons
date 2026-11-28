package demo;

public class Add extends BinaryOperation {
    public Add() {
        super("+");
    }
    
    public double apply(double left, double right) {
        return left + right;
    }
}
