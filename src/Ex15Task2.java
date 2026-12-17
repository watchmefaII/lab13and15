import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

public class Ex15Task2 {
    public static ArrayList<Student> loadStudents(String filePath) {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath, StandardCharsets.UTF_16))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.replace("\uFEFF", "").trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\\t+");
                if (parts.length == 3) {
                    String surname = parts[0].trim();
                    String name = parts[1].trim();
                    double score = Double.parseDouble(parts[2].trim().replace(",", "."));
                    students.add(new Student(name, surname, score));
                } else {
                    String[] words = line.split("\\s+");
                    if (words.length >= 3) {
                        double score = Double.parseDouble(words[words.length - 1].replace(",", "."));
                        String name = words[words.length - 2];
                        String surname = String.join(" ", Arrays.copyOf(words, words.length - 2));
                        students.add(new Student(name, surname, score));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return students;
    }

    public static void main(String[] args) {
        ArrayList<Student> students = loadStudents("studentsEN.txt");

        System.out.println("Students with grade 5:");
        students.stream()
                .filter(s -> s.getScore() == 5)
                .forEach(s -> System.out.println(s));

        double averageScore = students.stream()
                .mapToDouble(Student::getScore)
                .average()
                .orElse(0.0);
        System.out.printf("\nAverage grade: %.2f%n", averageScore);

        long countGradeFive = students.stream()
                .filter(s -> s.getScore() == 5)
                .count();
        System.out.println("Number of students with grade 5: " + countGradeFive);
    }
}