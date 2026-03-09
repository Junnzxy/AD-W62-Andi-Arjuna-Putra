class Intern extends Employee {
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + 300000;
    }
    
    @Override
    public String getRole() {
        return "Intern";
    }
}