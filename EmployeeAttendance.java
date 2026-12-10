import java.util.LinkedList;
import java.util.Scanner;

class Employee {
    int EmployeeID;
    String EmployeeName;

    Employee(int EmployeeID, String EmployeeName) {
        this.EmployeeID = EmployeeID;
        this.EmployeeName = EmployeeName;
    }
}

public class EmployeeAttendance {
    static void addEmployee(LinkedList<Employee> list, Scanner sc) {
        System.out.println("enter employee Id");
        int ID = sc.nextInt();
        sc.nextLine();
        boolean found = true;
        while (found) {
            found = false;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).EmployeeID == ID) {
                    found = true;
                    System.out.println(" ID already exit Reenter ID :");
                    ID = sc.nextInt();
                    sc.nextLine();
                    break;
                }
            }
        }
        System.out.println("Enter employee name:");
        String Name = sc.nextLine();
        Employee e = new Employee(ID, Name);
        list.add(e);

    }

    static void removeEmployee(LinkedList<Employee> list, Scanner sc) {
        System.out.println("enter employee Id");
        int ID = sc.nextInt();
        sc.nextLine();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).EmployeeID == ID) {
                found = true;
                list.remove(i);
                break;

            }
        }
        if (!found) {
            System.out.println(" ID not found");
        }

    }

    static void Display(LinkedList<Employee> list) {
        if (list.isEmpty()) {
            System.out.println("No employees are currently present.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println("Employee ID:" + list.get(i).EmployeeID);
            System.out.println("Employee Name:" + list.get(i).EmployeeName);
        }
    }

    static void checkEmployee(LinkedList<Employee> list, Scanner sc) {
        System.out.println("enter employee Id");
        int ID = sc.nextInt();
        sc.nextLine();
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).EmployeeID == ID) {
                found = true;
                System.out.println("employee Name:" + list.get(i).EmployeeName);
                break;

            }
        }
        if (!found) {
            System.out.println(" ID not found");
        }

    }

    static void EmployeeList(LinkedList<Employee> list) {
        System.out.println("Number of employees present:" + list.size());
    }

    public static void main(String[] args) {
        LinkedList<Employee> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. addEmployee");
            System.out.println("2. removeEployee");
            System.out.println("3. Display");
            System.out.println("4. checkEmployee");
            System.out.println("5. EmployeeList");
            System.out.println("6. Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    addEmployee(list, sc);
                }
                    break;
                case 2: {
                    removeEmployee(list, sc);
                }
                    break;
                case 3: {
                    Display(list);
                }
                    break;
                case 4: {
                    checkEmployee(list, sc);
                }
                    break;
                case 5: {
                    EmployeeList(list);
                }
                    break;
                case 6: {
                    System.out.println("Exit");
                }
                    break;
                default: {
                    System.out.println("Invalid entry");
                }
                    break;
            }
        } while (choice != 6);

    }

}
