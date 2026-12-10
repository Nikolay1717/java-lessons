package demo;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in, System.console().charset());
        ScientificCalculator calculator = new ScientificCalculator("научный");
        List<String> history = new ArrayList<>();
        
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
                        history.add(operation + " = " + result);
                    }
                    default -> {
                        Command command = Command.find(operation);
                        if (command == null) {
                            System.out.println("Неизвестная операция");
                            continue;
                        }
                        double result = command.operation().apply(Double.parseDouble(firstNumber), Double.parseDouble(secondNumber));
                        System.out.println("Результат: " + result);
                        history.add(operation + " = " + result);
                    }
                }
            } catch (NumberFormatException error) {
                System.out.println("Нужно число");
            } catch (IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
        }
        scanner.close();

        System.out.println("История:");
        for (String line : history) {
            System.out.println(line);
        }

        System.out.println("Операций: " + calculator.operations());
    }
}
