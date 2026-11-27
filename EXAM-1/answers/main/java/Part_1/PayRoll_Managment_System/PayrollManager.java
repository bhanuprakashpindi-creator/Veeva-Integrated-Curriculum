package Part_1.PayRoll_Managment_System;

import Part_1.PayRoll_Managment_System.Exceptions.BaseSalaryException;
import Part_1.PayRoll_Managment_System.Exceptions.BonusException;
import Part_1.PayRoll_Managment_System.Exceptions.HourlyRateException;
import Part_1.PayRoll_Managment_System.Exceptions.HoursWorkedException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class PayrollManager{
    static List<Employee> employeeList=new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        int choice;
        do
        {
            System.out.println("1.Add Full Time Employee\n2.Add Contract Employee\n3.Get Department Wise Total Salary\n4.Get Top Earners Based On Threshold\n5.EXIT");
            System.out.println("Enter The Option:");
            choice=scanner.nextInt();
            scanner.nextLine();
            switch (choice)
            {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addContractEmployee();
                    break;
                case 3:
                    Map<String,Double> records = getDepartmentWiseTotalSalary();
                    if (records.isEmpty()) System.out.println("No Records Found");
                    else System.out.println("Department-wise Total Salary: "+records);
                    break;
                case 4:
                    System.out.println("Enter The Threshold: ");
                    double threshold=scanner.nextDouble();
                    scanner.nextLine();
                   List<String> employeeNames =  getTopEarners(threshold);
                   if (employeeNames.isEmpty()) System.out.println("No Employee Found With Earnings Higher Than Threshold - "+threshold);
                   else System.out.println("Top Earners ( > "+threshold+"): "+employeeNames);
                   break;
                case 5:
                    scanner.close();
                    System.out.println("Thank You, Logging Out....");
                    break;
                default:
                    System.out.println("Enter The Correct Option");
            }
        }
        while (choice!=5);
    }

    public static  void addFullTimeEmployee()
    {
        System.out.println("Enter The Employee ID: ");
        int id=scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter The Employee Name: ");
        String name=scanner.nextLine();
        System.out.println("Enter The Employee Department: ");
        String department=scanner.nextLine();
        System.out.println("Enter The Employee's Base Salary: ");
        double baseSalary=scanner.nextDouble();
        scanner.nextLine();
        if (baseSalary <0)
        {
           throw new BaseSalaryException("BaseSalary Should Not Be Negative");
        }
        System.out.println("Enter The Employee's Bonus: ");
        double bonus=scanner.nextDouble();
        scanner.nextLine();
        if (bonus <0 )
        {
           throw new BonusException("Bonus Should Not Be Negative");
        }
        FullTimeEmployee fullTimeEmployee=new FullTimeEmployee(id,name,department,baseSalary,bonus);
        employeeList.add(fullTimeEmployee);
        System.out.println("FullTime Employee Added SuccessFully!!!");
    }
    public static  void addContractEmployee()
    {
        System.out.println("Enter The Contract Employee ID: ");
        int id=scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter The Contract Employee Name: ");
        String name=scanner.nextLine();
        System.out.println("Enter The Contract Employee Department: ");
        String department=scanner.nextLine();
        System.out.println("Enter The Contract Employee's hourlyRate: ");
        double hourlyRate=scanner.nextDouble();
        scanner.nextLine();
        if (hourlyRate <0)
        {
            throw new HourlyRateException(" hourlyRate Should Not Be Negative");
        }
        System.out.println("Enter The Contract Employee's hoursWorked: ");
        int hoursWorked=scanner.nextInt();
        scanner.nextLine();
        if (hoursWorked < 0 )
        {
            throw new HoursWorkedException(" hoursWorked Should Not Be Negative");
        }
       ContractEmployee contractEmployee=new ContractEmployee(id,name,department,hourlyRate,hoursWorked);
        employeeList.add(contractEmployee);
        System.out.println("Contract Employee Added SuccessFully!!!");
    }

    public static Map<String, Double> getDepartmentWiseTotalSalary()
    {
       return  employeeList.stream()
               .collect(Collectors.groupingBy(Employee::getDepartment,
                       Collectors.summingDouble(employee->employee.calculateSalary())));
    }

    public  static List<String> getTopEarners(double threshold)
    {
       return employeeList.stream()
               .filter(employee -> employee.calculateSalary() > threshold)
               .map(employee -> employee.getName())
               .sorted().toList();
    }
}
