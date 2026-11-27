package Part_1.PayRoll_Managment_System;

public class FullTimeEmployee extends Employee{

    private double baseSalary;
    private double bonus;

    FullTimeEmployee(int id, String name, String department,double baseSalary,double bonus)
    {
        super(id,name,department);
        this.baseSalary=baseSalary;
        this.bonus=bonus;
    }

    @Override
    double calculateSalary() {
        return baseSalary+bonus;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public double getBonus() {
        return bonus;
    }
}
