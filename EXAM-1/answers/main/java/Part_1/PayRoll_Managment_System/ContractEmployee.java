package Part_1.PayRoll_Managment_System;

public class ContractEmployee extends Employee{
    private double hourlyRate;
    private int  hoursWorked;


    ContractEmployee(int id, String name, String department,double hourlyRate,int hoursWorked)
    {
        super(id,name,department);
        this.hourlyRate=hourlyRate;
        this.hoursWorked=hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }


    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    double calculateSalary() {
        return  hoursWorked * hourlyRate;
    }
}
