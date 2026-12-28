
// Name: Kumadey Aurelia Esenam
// Student ID: 22438158
// Question 3

public class Intern extends Employee {

    public Intern(String name, String staffId, double monthlySalary){
        super(name, staffId, 1200.00);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
