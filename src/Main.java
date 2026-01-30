import java.util.ArrayList;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/>
// or click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

abstract class Employe {

    private String name;
    private int id;

    public Employe(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [ name = " + name +
                " , id = " + id +
                ", salary = " + calculateSalary() + " ]";
    }
}

class FullTimeEmployee extends Employe {

    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employe {

    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class PayrollSystem {

    private ArrayList<Employe> employeList;

    public PayrollSystem() {
        employeList = new ArrayList<>();
    }

    public void addEmployee(Employe employe) {
        employeList.add(employe);
    }

    public void removeEmployee(int id) {
        Employe employeeToRemove = null;

        for (Employe employe : employeList) {
            if (employe.getId() == id) {
                employeeToRemove = employe;
                break;
            }
        }

        if (employeeToRemove != null) {
            employeList.remove(employeeToRemove);
        }
    }

    public void displayEmployees() {
        for (Employe employe : employeList) {
            System.out.println(employe);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        PayrollSystem payrollSystem = new PayrollSystem();

        FullTimeEmployee emp1 =
                new FullTimeEmployee("chandan", 1, 70000);

        PartTimeEmployee emp2 =
                new PartTimeEmployee("roshan", 2, 5, 100);

        payrollSystem.addEmployee(emp1);
        payrollSystem.addEmployee(emp2);

        System.out.println("Initial Employee Details");
        payrollSystem.displayEmployees();

        System.out.println("Removing Employes");
        payrollSystem.removeEmployee(2);

        System.out.println("Remaining Employees Details");
        payrollSystem.displayEmployees();
    }
}
