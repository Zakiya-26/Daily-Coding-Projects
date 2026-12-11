import java.util.HashMap;
import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class EmployeeSalary {
    static void addEmployee(HashMap<Integer, Employee> map, Scanner sc) {
        System.out.println("enter Employee Id");
        int id = sc.nextInt();
        sc.nextLine();
        while (map.containsKey(id)) {;
                System.out.println("id already exit enter different id");
                id = sc.nextInt();
                sc.nextLine();
        }
        System.out.println("enter Employee name:");
        String name = sc.nextLine();
        System.out.println("Enter salary");
        double salary = sc.nextDouble();
        sc.nextLine();
        Employee e = new Employee(name, salary);
        map.put(id, e);

    }

    static void searchEmployee(HashMap<Integer, Employee> map, Scanner sc) {
        System.out.println("Enter Employee Id");
        int id = sc.nextInt();

        if (map.containsKey(id)) {
            Employee e = map.get(id);

            System.out.println("Id: " + id);
            System.out.println("Name: " + e.name);
            System.out.println("Salary: " + e.salary);
        } else {
            System.out.println("Id not found");
        }
    }

    static void updateEmployee(HashMap<Integer, Employee> map, Scanner sc) {
        System.out.println("enter Employee Id");
        int id = sc.nextInt();
        sc.nextLine();

        Employee emp = map.get(id);
        if (emp != null) {
            System.out.println("enter employee salary");
            double s = sc.nextDouble();
            sc.nextLine();
            emp.salary = s;
        } else {
            System.out.println("Id not found");
        }
    }

    static void removeEmployee(HashMap<Integer, Employee> map, Scanner sc) {
        System.out.println("enter Employee Id");
        int id = sc.nextInt();
        sc.nextLine();
        if (map.containsKey(id)) {
            map.remove(id);
        } else {
            System.out.println("ID not found");
        }
    }

    static void display(HashMap<Integer, Employee> map) {
        for (Employee e : map.values()) {
            if (e.salary > 50000) {
                System.out.println(e.name);
            }
        }
    }

    public static void main(String[] args) {
        HashMap<Integer, Employee> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. addEmployee");
            System.out.println("2. searchEployee");
            System.out.println("3. updateEmployee");
            System.out.println("4. removeEmployee");
            System.out.println("5. display");
            System.out.println("6. Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    addEmployee(map, sc);
                }
                    break;
                case 2: {
                    searchEmployee(map, sc);
                }
                    break;
                case 3: {
                    updateEmployee(map, sc);
                }
                    break;
                case 4: {
                    removeEmployee(map, sc);
                }
                    break;
                case 5: {
                    display(map);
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
