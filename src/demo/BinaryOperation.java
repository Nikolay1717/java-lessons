package demo;

public abstract class BinaryOperation implements Operation {
    private final String name;
    
    public BinaryOperation(String name) {
        this.name = name;
    }

    public String name() {
        return name;
    }
}
