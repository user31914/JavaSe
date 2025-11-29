package day16.Homework.Homework3;

import java.time.LocalDate;

public class Employee {
    private String name;
    private LocalDate joinTime;
    private int salary;

    public Employee(String name, LocalDate joinTime, int salary) {
        this.name = name;
        this.joinTime = joinTime;
        this.salary = salary;
    }

    public Employee() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getJoinTime() {
        return joinTime;
    }

    public void setJoinTime(LocalDate joinTime) {
        this.joinTime = joinTime;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
