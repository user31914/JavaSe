package day10.HomeWork;

public class Employee {
    private String name;
    private String job;
    private int salary;
    private String cause;

    public Employee() {
    }

    public Employee(String name, String job, int salary, String cause) {
        this.name = name;
        this.job = job;
        this.salary = salary;
        this.cause = cause;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getJob() {
        return job;
    }

    public void setJob(String job) {
        this.job = job;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getCause() {
        return cause;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }
}
