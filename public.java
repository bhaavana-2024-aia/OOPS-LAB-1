// StudentDemo.java
public class StudentDemo {
    public static void main(String[] args) {
        // Create objects of Student
        Student student1 = new Student();
        Student student2 = new Student();

        // Assign values to student1
        student1.name = "Alice";
        student1.age = 20;
        student1.marks = 85.5;

        // Assign values to student2
        student2.name = "Bob";
        student2.age = 22;
        student2.marks = 91.0;

        // Call methods
        student1.displayDetails();
        student1.checkPass();

        System.out.println(); // Line break

        student2.displayDetails();
        student2.checkPass();
    }
}

// Define the Student class
class Student {
    // Member variables (fields)
    String name;
    int age;
    double marks;

    // Member function to display student details
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Marks: " + marks);
    }

    // Member function to check if student has passed
    void checkPass() {
        if (marks >= 40) {
            System.out.println(name + " has passed.");
        } else {
            System.out.println(name + " has failed.");
        }
    }
}
