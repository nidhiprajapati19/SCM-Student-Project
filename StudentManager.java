import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(int id, String name) {
        students.add(new Student(id, name));
        System.out.println("✅ Student added successfully!");
    }

    // Display Students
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

    // Search Student
    public void searchStudent(int id) {
        boolean found = false;
        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("🔍 Student Found:");
                s.display();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("❌ Student not found");
        }
    }

    // Delete Student
    public void deleteStudent(int id) {
        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            System.out.println("🗑 Student deleted successfully");
        } else {
            System.out.println("❌ Student not found");
        }
    }

    // Count Students
    public void countStudents() {
        System.out.println("📊 Total Students: " + students.size());
    }

    // ⭐ NEW FEATURE: Update Student
    public void updateStudent(int id, String newName) {
        boolean found = false;

        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(newName);
                System.out.println("✏ Student updated successfully!");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ Student not found");
        }
    }
}