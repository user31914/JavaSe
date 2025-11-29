package day18.HomeWork2;

import java.time.LocalDate;

public class Employee {
    private String id;
    private String name;
    private String gender;
    private int age;
    private LocalDate startDate;
    private int salary;
    private String workAddress;

    public Employee() {
    }

    public Employee(String id, String name, String gender, int age, LocalDate startDate, int salary, String workAddress) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.startDate = startDate;
        this.salary = salary;
        this.workAddress = workAddress;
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

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getWorkAddress() {
        return workAddress;
    }

    public void setWorkAddress(String workAddress) {
        this.workAddress = workAddress;
    }

    @Override
    public String toString() {
        return
                "工号:" + id +
                        ", 姓名:" + name +
                        ", 性别:" + gender +
                        ", 年龄:" + age +
                        ", 入职日期:" + startDate +
                        ", 工资:" + salary +
                        ", 工作地址:" + workAddress
                ;
    }
}