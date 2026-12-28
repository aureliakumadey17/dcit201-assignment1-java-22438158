// Name: Kumadey Aurelia Esenam
// Student ID: 22438158
// Question 3

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Aurelia Kumadey", "S001", 3000.00),
            new HourlyEmployee("Jeho Asante", "S002", 20.00, 170),
            new CommissionEmployee("Esi Otubea Blay", "S003", 2000.00, 10000.00, 0.05),
            new Intern("Yawala Teng", "S100", 1200.00)
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.println();

        System.out.println("Total Payroll: GHS " + Payroll.totalPayroll(staff));

        System.out.println("10% Bonus: GHS " + Payroll.calculateBonus(staff[0]));

        System.out.println("15% Bonus: GHS " + Payroll.calculateBonus(staff[0], 15));

        System.out.println();
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}