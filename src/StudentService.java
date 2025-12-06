import java.io.*;
import java.util.*;

public class StudentService {
    private List<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.txt";

    public StudentService() {
        loadStudents();
    }

    public void addStudent(Student s) {
        students.add(s);
        saveStudents();
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        students.forEach(s -> System.out.println(s.getId() + " - " + s.getName() + " - " + s.getAge()));
    }

    public void searchStudent(String name) {
        students.stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .forEach(s -> System.out.println(s.getId() + " " + s.getName() + " " + s.getAge()));
    }

    private void loadStudents() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                students.add(new Student(Integer.parseInt(data[0]), data[1], Integer.parseInt(data[2])));
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void saveStudents() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Student s : students) {
                bw.write(s.toString());
                bw.newLine();
            }
            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
