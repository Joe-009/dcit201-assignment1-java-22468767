// Name: Joel Nii Nortey Adumuah | Student ID: 22468767 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Owusu", "S001", 3000),
                new HourlyEmployee("Kwame Asante", "H001", 20, 170),
                new CommissionEmployee("Esi Boateng", "C001", 1500, 20000, 0.05),
                new Intern("Yaw Mensah", "I001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));
        System.out.println("Default bonus: GHS " + Payroll.calculateBonus(staff[1]));
        System.out.println("15% bonus: GHS " + Payroll.calculateBonus(staff[1], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}