class Programmer extends Employee {
    public Programmer(String name, double baseSalary) {
        super(name, baseSalary);
    }
    
    @Override
    public double calculateSalary() {
        return baseSalary + 1000000;
    }
    
    @Override
    public String getRole() {
        return "Programmer";
    }
}