import java.util.Arrays;
import java.util.List;

public class Practice_3 {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Ram", "IT", 50000, 25),
                new Employee(2, "Krishna", "HR", 30000, 24),
                new Employee(3, "Bhanu", "IT", 70000, 22),
                new Employee(4, "Ravi", "HR", 40000, 27),
                new Employee(5, "Arjun", "Finance", 60000, 29),
                new Employee(6, "Kiran", "IT", 80000, 26),
                new Employee(7, "Sita", "Finance", 50000, 23),
                new Employee(8, "Raj", "Sales", 45000, 28),
                new Employee(9, "Vijay", "Sales", 55000, 30),
                new Employee(10, "Manoj", "IT", 90000, 31)
        );

        // Phase-1

        //	Find employees whose salary is greater than 50,000
        System.out.println("Find employees whose salary is greater than 50,000");
       List<Employee> updatedList =  employees.stream().filter(emp-> emp.getSalary() > 50000).toList();
       updatedList.forEach(System.out::println);

       //	Find employees belonging to IT department
        System.out.println("\tFind employees belonging to IT department");
        updatedList = employees.stream().filter(emp-> emp.getDepartment().equalsIgnoreCase("IT")).toList();
        updatedList.forEach(System.out::println);

        //	Get only employee names
        System.out.println("\tGet only employee names");
       List<String> names=   employees.stream().map(emp-> emp.getName()).toList();
        for (String name : names) {
            System.out.print(name+",");
        }

        //

    }
}
class Employee {
    int id;
    String name;
    String department;
    int salary;
    int age;

    Employee(int id, String name, String department,
             int salary, int age) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    @Override
    public String toString() {
        return name + " | " + department + " | " + salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}