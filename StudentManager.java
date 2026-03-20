import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(int id, String name) {
        students.add(new Student(id, name));
        System.out.println("✅ Student added successfully!");
    }

    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No students found.");
        } else {
            System.out.println("\n📋 Student List:");
            for (Student s : students) {
                s.display();
            }
        }
    }
}