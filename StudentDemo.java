/*
 * Program 1: Program to Create a Student Class and Display Student Details
 */
class Student {
    private int rollNo;
    private String name;
    private String branch;
    private int semester;
    private double cgpa;

    public Student(int rollNo, String name, String branch, int semester, double cgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
        this.cgpa = cgpa;
    }

    public void display() {
        System.out.println("Roll No   : " + rollNo);
        System.out.println("Name      : " + name);
        System.out.println("Branch    : " + branch);
        System.out.println("Semester  : " + semester);
        System.out.println("CGPA      : " + cgpa);
        System.out.println("-----------------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Hamdan", "Civil Engineering", 5, 8.5);
        Student s2 = new Student(102, "Chirag", "Computer Science", 5, 9.1);
        Student s3 = new Student(103, "Ravikiran", "Information Science", 5, 8.8);

        System.out.println("===== STUDENT DETAILS =====");
        s1.display();
        s2.display();
        s3.display();
    }
}
