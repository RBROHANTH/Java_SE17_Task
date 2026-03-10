package record;
record Employee(String name, double salary) {
    public Employee {//canonical constructor
        if (salary < 20000.0) {
            System.out.println("Employee is eligible for a loan.");
        }else if (salary >= 20000.0) {
            System.out.println("Employee is not eligible for a loan.");
        } else {
            throw new IllegalArgumentException("Salary must be at least 20000.0");
        }
    }
}