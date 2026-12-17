import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Ex13Task2 {
    public static void main(String[] args) {
        Set<String> employees = new HashSet<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    employees.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        System.out.println("Unique employees count: " + employees.size());
        for (String employee : employees) {
            System.out.println(employee);
        }

        String searchEmployee = "Anna Kowalska";
        System.out.println("\nContains '" + searchEmployee + "': " + employees.contains(searchEmployee));
    }
}