import java.util.ArrayList;

class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student s) {

    for (Student existing : students) {

        if (existing.getRoll() == s.getRoll()) {
            System.out.println("Roll number already exists!");
            return;
        }
    }

    students.add(s);
    System.out.println("Student added successfully!");
}

    // Display all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
            System.out.println("-----------");
        }
    }

    // Search student by roll number
    public void searchStudent(int roll) {

        for (Student s : students) {

            if (s.getRoll() == roll) {
                System.out.println("Student found:");
                s.display();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Update student marks
    public void updateMarks(int roll, double marks) {

        for (Student s : students) {

            if (s.getRoll() == roll) {
                s.setMarks(marks);
                System.out.println("Marks updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    // Delete student
    public void deleteStudent(int roll) {

        for (Student s : students) {

            if (s.getRoll() == roll) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}
