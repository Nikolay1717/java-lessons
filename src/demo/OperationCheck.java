package demo;

public class OperationCheck {
    
    public static void main(String[] args) {
        check("2 + 3", new Add().apply(2, 3), 5);
        check("5 - 2", new Subtract().apply(5, 2), 3);
        check("4 * 5", new Multiply().apply(4, 5), 20);
        check("10 / 4", new Divide().apply(10, 4), 2.5);
    
        ScientificCalculator calculator = new ScientificCalculator("тест");
        check("квадрат 5", calculator.square(5), 25);
        check("счетчик", calculator.operations(), 1);

        try {
            new Divide().apply(10, 0);
            throw new IllegalStateException("деление на ноль не выбросило ошибку");
        } catch (IllegalArgumentException error) {
            System.out.println("деление на ноль - ок");
        }
        
        check("2 + 3 enum", Command.find("+").operation().apply(2, 3), 5);
        check("5 - 2 enum", Command.find("-").operation().apply(5, 2), 3);
    
        System.out.println("Все проверки прошли");
    }

    static void check(String title, double actual, double expected) {
        if (actual == expected) {
            System.out.println(title + " - ok");
        } else {
            throw new IllegalStateException(title + ": ожидалось " + expected + ", получилось " + actual);
        }
    }
}
