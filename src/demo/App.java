package demo;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) throws IOException {
        
        Scanner scanner = new Scanner(System.in, System.console().charset());
        ScientificCalculator calculator = new ScientificCalculator("научный");
        List<HistoryEntry> history = new ArrayList<>();
        List<String> lines = new ArrayList<>();

        Path path = Path.of("history.txt");
        if (Files.exists(path)) {
            for (String line : Files.readAllLines(path)) {
                String[] parts = line.split(" = ", 2);
                history.add(new HistoryEntry(parts[0], Double.parseDouble(parts[1])));
            }
        }
        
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
                        history.add(new HistoryEntry(operation, result));
                    }
                    default -> {
                        Command command = Command.find(operation);
                        if (command == null) {
                            System.out.println("Неизвестная операция");
                            continue;
                        }
                        double result = command.operation().apply(Double.parseDouble(firstNumber), Double.parseDouble(secondNumber));
                        System.out.println("Результат: " + result);
                        history.add(new HistoryEntry(operation, result));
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
        for (HistoryEntry entry : history) {
            String line = entry.operation() + " = " + entry.result();
            System.out.println(line);
            lines.add(line);
        }

        Files.write(Path.of("history.txt"), lines);
        System.out.println("Операций: " + calculator.operations());
    }
}
