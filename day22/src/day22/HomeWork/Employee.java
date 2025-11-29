package day22.HomeWork;

import java.time.LocalDate;

public class Employee {
    private String id;
    private String name;
    private String gender;
    private int age;
    private int salary;
    private String department;
    private LocalDate startDate;

    public Employee() {
    }

    public Employee(String id, String name, String gender, int age, int salary, String department, LocalDate startDate) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.salary = salary;
        this.department = department;
        this.startDate = startDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return "员工信息:" +
                "编号:" + id +
                ", 姓名:" + name +
                ", 性别:" + gender +
                ", 年龄:" + age +
                ", 工资:" + salary +
                ",部门:" + department +
                ", 入职日期:" + startDate;
    }
}
