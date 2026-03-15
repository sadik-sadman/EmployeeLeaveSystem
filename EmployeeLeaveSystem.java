import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

class Employee {

    String id;
    String name;
    String dob;
    String email;
    LocalDate joiningDate;
    String type;

    int vacationLeave;
    int sickLeave;

    public Employee(String id, String name, String dob, String email, LocalDate joiningDate, String type) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.email = email;
        this.joiningDate = joiningDate;
        this.type = type;
    }

    public void calculateLeave() {

        int totalVacation = 0;
        int totalSick = 0;

        if(type.equalsIgnoreCase("Officer")) {
            totalVacation = 15;
            totalSick = 10;
        }
        else if(type.equalsIgnoreCase("Staff")) {
            totalVacation = 10;
            totalSick = 7;
        }

        int year = joiningDate.getYear();

        int totalDaysInYear = joiningDate.isLeapYear() ? 366 : 365;

        LocalDate endOfYear = LocalDate.of(year,12,31);

        long daysWorked = ChronoUnit.DAYS.between(joiningDate,endOfYear) + 1;

        double vac = (daysWorked * totalVacation) / (double) totalDaysInYear;
        double sick = (daysWorked * totalSick) / (double) totalDaysInYear;

        vacationLeave = roundLeave(vac);
        sickLeave = roundLeave(sick);
    }

    private int roundLeave(double value) {

        double decimal = value - Math.floor(value);

        if(decimal < 0.5)
            return (int)Math.floor(value);
        else
            return (int)Math.ceil(value);
    }

    public void display() {

        System.out.println("\nEmployee Details");
        System.out.println("-------------------------");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Email: " + email);
        System.out.println("Joining Date: " + joiningDate);
        System.out.println("Employee Type: " + type);
        System.out.println("Vacation Leave: " + vacationLeave);
        System.out.println("Sick Leave: " + sickLeave);
    }
}

public class EmployeeLeaveSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee[] employees = new Employee[3];

        for(int i=0;i<3;i++) {

            System.out.println("\nEnter Employee " + (i+1) + " Information");

            System.out.print("ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Date of Birth (yyyy-mm-dd): ");
            String dob = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Joining Date (yyyy-mm-dd): ");
            LocalDate joiningDate = LocalDate.parse(sc.nextLine());

            System.out.print("Employee Type (Officer/Staff): ");
            String type = sc.nextLine();

            employees[i] = new Employee(id,name,dob,email,joiningDate,type);

            employees[i].calculateLeave();
        }

        System.out.println("\n======= Employee Leave Information =======");

        for(Employee emp : employees) {
            emp.display();
        }

        sc.close();
    }
}