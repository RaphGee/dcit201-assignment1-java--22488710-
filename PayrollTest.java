public class PayrollTest {
 public static void main(String[] args) {
   Employee[] staff = {
    new Employee("Ama Mensah", "S001", 5000),
    new HourlyEmployee("Kofi Boateng", "H002", 20, 170),
    new CommissionEmployee("Esi Owusu", "C003", 2000, 30000, 0.05),
    new Intern("Yaw Asante", "I004")
  };

  for (Employee e : staff) {
    System.out.println(e);
    System.out.println(Payroll.describe(e));
    System.out.println();
 }

   System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
   System.out.printf("Default bonus for %s: GHS %.2f%n",
     staff[0].getName(), Payroll.calculateBonus(staff[0]));
   System.out.printf("15%% bonus for %s: GHS %.2f%n",
     staff[0].getName(), Payroll.calculateBonus(staff[0], 15));
    }
}
