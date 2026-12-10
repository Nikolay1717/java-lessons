package demo;

public enum Command {
    ADD("+", new Add()),
    SUBTRACT("-", new Subtract()),
    MULTIPLY("*", new Multiply()),
    DIVIDE("/", new Divide());

    private final String symbol;
    private final Operation operation;

    Command(String symbol, Operation operation) {
        this.symbol = symbol;
        this.operation = operation;
    }

    public String symbol() {
        return symbol;
    }

   public Operation operation() {
    return operation;
   }

   public static Command  find(String symbol) {
    for (Command command : values()) {
       if (command.symbol.equals(symbol)) {
        return command;
       }
    }
    return null;
   } 
}
