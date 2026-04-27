
import java.io.*;
import java.util.*;

public abstract class Employee extends User {
    private String department;
    private double salary;

    public Employee(String id, String name, String email,
                    String password, String department, double salary) {
        super(id, name, email, password);
        this.department = department;
        this.salary = salary;
    }

    public void sendMessage(Employee recipient, String message) {
        System.out.println("Message from " + getName() +
                          " to " + recipient.getName() + ": " + message);
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "Employee{id=" + getId() + ", name=" + getName() +
               ", department=" + department + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Employee)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), department);
    }
}