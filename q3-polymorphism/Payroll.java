// Name: Kumadey Aurelia Esenam
// Student ID: 22438158
// Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total = total + employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee e){
        return calculateBonus(e, 10.00);
    }

    public static double calculateBonus(Employee e, double percent){
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e){

        if (e instanceof HourlyEmployee hourly) {
            return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";

        } else if (e instanceof CommissionEmployee commission){
            return commission.getName() + " made sales of GHS " + commission.getSalesTotal();

        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
