import org.openqa.selenium.net.HostIdentifier;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class FilesPractice {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException, ClassNotFoundException {
//        File file=new File("students.txt");
//        file.createNewFile();
//        // writing student details into file
//        //Accept student name, ID and marks from the user.
//        FileWriter fileWriter=new FileWriter(file,true);
//        System.out.println("Enter Student Name:");
//        String  name=sc.nextLine();
//        fileWriter.write("Student Name: "+name+",");
//        System.out.println("Enter Student Id:");
//        String id=sc.nextLine();
//        fileWriter.write("Student Id: "+id+",");
//        System.out.println("Stundet Marks:");
//        String marks=sc.nextLine();
//        fileWriter.write("Student marks: "+marks+"\n");
//        System.out.println("Enter Student Name:");
//          name=sc.nextLine();
//        fileWriter.write("Student Name: "+name+",");
//        System.out.println("Enter Student Id:");
//         id=sc.nextLine();
//        fileWriter.write("Student Id: "+id+",");
//        System.out.println("Stundet Marks:");
//         marks=sc.nextLine();
//        fileWriter.write("Student marks: "+marks+"\n");
//        int count=0;
//        fileWriter.close();
//        try(BufferedReader bufferedReader=new BufferedReader(new FileReader(file)))
//        {
//            String line;
//            while ((line = bufferedReader.readLine())!=null)
//            {
//                System.out.println(line);
//                count++;
//            }
//        }
//        System.out.println("Total No.of Students: "+count);
//        //search for student using id
//        System.out.println("Enter Student id:");
//        id=sc.nextLine();
//        try (BufferedReader bufferedReader=new BufferedReader(new FileReader(file)))
//        {
//            String line;
//            boolean isFound=false;
//            while ((line= bufferedReader.readLine())!=null)
//            {
//                String arr[]=line.split(",");
//                String id2=arr[1].replace("Student Id: ","");
//                if (id.equalsIgnoreCase(id2))
//                {
//                    System.out.println("Student Found");
//                    System.out.println(line);
//                    isFound=true;
//                }
//            }
//            if (!isFound)
//                System.out.println("Student with this id not found!!!");

        File file = new File("Student1.txt");
        if (!file.exists()) {
            file.createNewFile();
        }
        System.out.println("Enter Employee Id:");
        String id=sc.nextLine();
        System.out.println("Enter Employee Name:");
      String  name=sc.nextLine();
        System.out.println("Enter department");
        String department= sc.nextLine();
        System.out.println("Employee Salary:");
        String salary=sc.nextLine();
        Employee employee=new Employee(id,name,department,salary);
         employee=new Employee(id,name,department,salary);
        ArrayList<Employee> employeeArrayList=new ArrayList<>();
         if (file.length()==0)
         {
             file.createNewFile();
             employeeArrayList.add(employee);
         ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream(file));
         objectOutputStream.writeObject(employeeArrayList);
             System.out.println("Student Added");
             objectOutputStream.close();
         }
         else {
             ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream(file));
             employeeArrayList =(ArrayList<Employee>) objectInputStream.readObject();
             objectInputStream.close();
             employeeArrayList.add(employee);
             ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(file));
             objectOutputStream.writeObject(employeeArrayList);
             System.out.println("Student Added");
             objectOutputStream.close();
         }
        System.out.println("Enter Another Employee Details: ");
        System.out.println("Enter Employee Id:");
        id=sc.nextLine();
        System.out.println("Enter Employee Name:");
        name=sc.nextLine();
        System.out.println("Enter department");
        department= sc.nextLine();
        System.out.println("Employee Salary:");
        salary=sc.nextLine();
         employee=new Employee(id,name,department,salary);
        ObjectInputStream objectInputStream=new ObjectInputStream(new FileInputStream(file));
        employeeArrayList = (ArrayList<Employee>) objectInputStream.readObject();
        employeeArrayList.add(employee);
        ObjectOutputStream objectOutputStream=new ObjectOutputStream(new FileOutputStream(file));
        objectOutputStream.writeObject(employeeArrayList);
        objectInputStream.close();
        ObjectInputStream objectInputStream2=new ObjectInputStream(new FileInputStream(file));
        employeeArrayList = (ArrayList<Employee>) objectInputStream2.readObject();
        employeeArrayList.forEach(System.out::println);
    }

static class Employee implements Serializable {
    String id;
    String name;
    String department;
    String salary;

    Employee(String id, String name, String department, String salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary='" + salary + '\'' +
                '}';
    }
}
}
