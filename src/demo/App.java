package demo;

import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class App {

    public static void main(String[] args) {

        // собрать словарь
        Map<String, Operation> operations = new HashMap<>();
        operations.put("+", new Add());
        operations.put("-", new Subtract());
        operations.put("*", new Multiply());
        operations.put("/", new Divide());
        
        Scanner scanner = new Scanner(System.in, System.console().charset());
        ScientificCalculator calculator = new ScientificCalculator("научный");

        while (true) {
            
            System.out.println("Операция (+, -, *, /, квадрат) или стоп:");
            String operation = scanner.nextLine().trim();
            if (operation.equals("стоп")) {
                break;
            }
            
            System.out.println("Первое число:");
            String firstNumber = scanner.nextLine();
            System.out.println("Второе число:");
            String secondNumber = scanner.nextLine();

            try {
                switch (operation) {
                    case "квадрат" -> {
                        int result = calculator.square(Integer.parseInt(firstNumber));
                        System.out.println("Результат: " + result);
                    }
                    default -> {
                        double firstNumberDouble = Double.parseDouble(firstNumber);
                        double secondNumberDouble = Double.parseDouble(secondNumber);
                        Operation operationObject = operations.get(operation);
                        if (operationObject == null) {
                            System.out.println("Неизвестная операция");
                            continue;
                        }
                        double result = operationObject.apply(firstNumberDouble, secondNumberDouble);
                        System.out.println("Результат: " + result);
                    }
                }
            } catch (NumberFormatException error) {
                System.out.println("Нужно число");
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
        scanner.close();
        System.out.println("Операций: " + calculator.operations());
    }
}
