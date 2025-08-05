import java.util.Scanner;

public class HDFCTrainingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        Employee emp = Employee.readEmployeeDetails(sc);

        System.out.println();
        emp.showDetails();
        System.out.println("Valid ID: " + Employee.validateID(String.valueOf(emp.id)));
        System.out.println();
        emp.trainingModule.showModule();


        int baseBonus = 5000;
        System.out.println("\nBonus (base " + baseBonus + "): " + emp.calculateBonus(baseBonus));
        System.out.println("Bonus (base " + baseBonus + ", rating 5): " + emp.calculateBonus(baseBonus, 5));

    }
}