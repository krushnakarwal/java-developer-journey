package com.constructor_and_method_overloading;

public class Employee 
{
	private String name;
    private int age;
    private double salary;

    // Constructor वापरूनही सुरक्षित initial values सेट करता येतात
    public Employee(String name, int age, double salary) {
        setName(name);
        setAge(age);
        setSalary(salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name.trim();
        } else {
            System.out.println("Invalid name! Name cannot be empty.");
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18 && age <= 65) {
            this.age = age;
        } else {
            System.out.println("Invalid age (" + age + ")! Must be between 18 and 65.");
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary (" + salary + ")! Salary must be positive.");
        }
    }

    // Increment साठी वेगळी controlled method
    public void giveIncrement(double hikeAmount) {
        if (hikeAmount > 0) {
            this.salary += hikeAmount;
        } else {
            System.out.println("Hike amount must be positive.");
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Krushna", 21, 25000);

        emp.setSalary(-5000);      // अडवलं जाईल -> Invalid salary
        emp.giveIncrement(5000); // 25000 + 5000 = 30000
        emp.setAge(15);          // अडवलं जाईल -> Invalid age

        System.out.println("Name: " + emp.getName());
        System.out.println("Age: " + emp.getAge());       // 21
        System.out.println("Salary: " + emp.getSalary()); // 30000.0
    }

}
