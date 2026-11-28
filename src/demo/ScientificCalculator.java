package demo;

public class ScientificCalculator extends Calculator {

    public ScientificCalculator(String name) {
        super(name);
    }
    
    public int square (int number) {
        return multiply(number, number);
    }

}
