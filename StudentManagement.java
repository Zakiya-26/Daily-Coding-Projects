import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String dpt;
    double marks;

    Student(int id, String name, String dpt, double marks) {
        this.id = id;
        this.name = name;
        this.dpt = dpt;
        this.marks = marks;
    }

    public void display() {
        System.out.println("student details");
        System.out.println("id:" + id);
        System.out.println("name:" + name);
        System.out.println("department:" + dpt);
        System.out.println("marks:" + marks);
    }

}

public class StudentManagement {

    static void addStudent(ArrayList<Student> a, Scanner sc) {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean found = true;

        while (found) {
            found = false;

            for (int i = 0; i < a.size(); i++) {
                if (a.get(i).id == id) {
                    found = true;
                    System.out.println("Student ID already exists. Try another ID.");
                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();
                    break;
                }
            }
        }

        sc.nextLine();

        System.out.println("Enter Student name:");
        String name = sc.nextLine();

        System.out.println("Enter department:");
        String dpt = sc.nextLine();

        System.out.print("Enter Student marks: ");
        double marks = sc.nextDouble();

        Student s = new Student(id, name, dpt, marks);
        a.add(s);

        System.out.println("Student added successfully!");
    }

    static void searchStudent(ArrayList<Student> a, Scanner sc) {
        System.out.print("Enter Student ID for searching: ");
        int searchID = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).id == searchID) {
                found = true;
                a.get(i).display();
            }
        }
        if (found == false) {
            System.out.println("Id not found");
        }
    }

    static void updateStudent(ArrayList<Student> a, Scanner sc) {
        System.out.print("Enter Student ID for updating: ");
        int searchID = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).id == searchID) {
                found = true;
                System.out.println("Enter new marks");
                double newmarks = sc.nextDouble();
                a.get(i).marks = newmarks;
                System.out.println("Marks updated successfully");
            }
        }
        if (!found) {
            System.out.println("Id not found");
        }
    }

    static void deleteStudent(ArrayList<Student> a, Scanner sc) {
        System.out.print("Enter Student ID for deleting: ");
        int searchID = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).id == searchID) {
                found = true;
                a.remove(i);
                System.out.println("Student details removed successfully");
                break;
            }
        }
        if (!found) {
            System.out.println("Id not found");
        }
    }

    static void displayTopStudent(ArrayList<Student> a) {

        boolean found = false;
        for (int i = 0; i < a.size(); i++) {
            if (a.get(i).marks > 80) {
                found = true;
                a.get(i).display();
            }
        }
        if (!found) {
            System.out.println("No students scored above 80");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> a = new ArrayList<>();
        int choice;
        do {
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Students Above 80");
            System.out.println("7. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("How many students do you want to add? ");
                    int n = sc.nextInt();
                    for (int i = 0; i < n; i++) {
                        addStudent(a, sc);
                    }
                    break;
                case 2:
                    for (int i = 0; i < a.size(); i++) {
                        a.get(i).display();
                    }
                    break;
                case 3:
                    searchStudent(a, sc);
                    break;
                case 4:
                    updateStudent(a, sc);
                    break;
                case 5:
                    deleteStudent(a, sc);
                    break;
                case 6:
                    displayTopStudent(a);
                    break;
                case 7:
                    System.out.println("exit");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter 1 to 7.");
                    break;
            }
        } while (choice != 7);

    }

}
