public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[4];
        
        employees[0] = new Manager("Chris", 5000000);
        employees[1] = new Programmer("Rikar", 4000000);
        employees[2] = new Programmer("Reno", 4500000);
        employees[3] = new Intern("Mario", 2000000);
        
        double totalPayroll = 0;
        
        for (Employee emp : employees) {
            emp.printInfo();
            totalPayroll += emp.calculateSalary();
        }
        
        System.out.println("Total Payroll: " + totalPayroll);
    }
}