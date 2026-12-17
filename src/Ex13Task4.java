import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class Ex13Task4 {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();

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

        Collections.sort(employees);
        System.out.println("Sorted with duplicates (A-Z):");
        for (String employee : employees) {
            System.out.println(employee);
        }

        Collections.sort(employees, Collections.reverseOrder());
        System.out.println("\nSorted with duplicates (Z-A):");
        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}