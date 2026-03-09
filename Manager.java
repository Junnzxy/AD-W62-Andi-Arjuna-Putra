class Manager extends Employee {
    public Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + 2000000;
    }
    
    @Override
    public String getRole() {
        return "Manager";
    }
}