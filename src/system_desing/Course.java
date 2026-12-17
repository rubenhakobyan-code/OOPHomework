package system_desing;

public class Course {
    private String courseName;
    private int capacity;
    private Student[] students;
    private int count = 0;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.students = new Student[capacity];
    }

    public void addStudent(Student student) {
        if (count == capacity) {
            System.out.println(student.getName() + " can't enroll, " + courseName + " is full");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println(student.getName() + " can't enroll, id " + student.getId()
                        + " is already in " + courseName);
                return;
            }
        }
        students[count] = student;
        count++;
        System.out.println(student.getName() + " enrolled in " + courseName);
    }

    public void showStudents() {
        System.out.println("Course: " + courseName);
        for (int i = 0; i < count; i++) {
            System.out.println("  " + students[i].getId() + " " + students[i].getName());
        }
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCapacity() {
        return capacity;
    }
}
