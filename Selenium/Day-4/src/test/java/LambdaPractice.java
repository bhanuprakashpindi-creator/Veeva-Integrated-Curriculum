//import java.util.ArrayList;
//import java.util.List;
//import java.util.function.Consumer;
//import java.util.function.Function;
//import java.util.function.Predicate;
//
//public class LambdaPractice {
//    public static void main(String[] args) {
//        List<Employee> employees = new ArrayList<>();
//
//        employees.add(new Employee(1, "Rahul", "IT", 60000, 25));
//        employees.add(new Employee(2, "Priya", "HR", 45000, 23));
//        employees.add(new Employee(3, "Arjun", "IT", 80000, 28));
//        employees.add(new Employee(4, "Sneha", "Finance", 55000, 26));
//        employees.add(new Employee(5, "Kiran", "IT", 35000, 22));
//        employees.add(new Employee(6, "Anjali", "HR", 70000, 30));
//
//        //Print the details of all employees using a Lambda Expression.
//        Consumer<Employee>  display = emp ->
//        {
//            System.out.println(emp);
//        };
//        employees.forEach(display);
//        //From our employee list, find employees whose salary is greater than ₹50,000.
//
//        Predicate<Employee> result=emp-> emp.salary > 50000;
//
//        for (Employee employee : employees) {
//            if (result.test(employee))
//            {
//                System.out.println(employee);
//            }
//        }
//        //Convert every employee's name into uppercase and print it.
//        Function<Employee,String> upperCase=emp->
//        {
//            return emp.name.toUpperCase();
//        };
//        for (Employee employee : employees) {
//            System.out.println(upperCase.apply(employee));
//        }
//        employees.sort((e1,e2)-> Double.compare(e1.salary,e2.salary));
//        employees.forEach(employee -> System.out.println(employee.name+"->"+employee.salary));
//        employees.sort((e1,e2)-> e1.name.compareTo(e2.name));
//        for (Employee employee : employees) {
//            System.out.println(employee.name);
//        }
//
//    }
//}
////class Employee {
////    int id;
////    String name;
////    String department;
////    double salary;
////    int age;
////
////    Employee(int id, String name, String department,
////             double salary, int age) {
////        this.id = id;
////        this.name = name;
////        this.department = department;
////        this.salary = salary;
////        this.age = age;
////    }
////
////    @Override
////    public String toString() {
////        return id + " " + name + " " + department
////                + " " + salary + " " + age;
////    }
//}