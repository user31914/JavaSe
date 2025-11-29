package day22;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Test5 {
    public static void main(String[] args) {
        List<Staff>list= Arrays.asList(new Staff("李白",23,10000),
                new Staff("白居易",29,14000),
                new Staff("李商隐",28,13000));
        //1.直接自然排序
//        list.forEach(System.out::println);
        //2.使用流自然排序
        list.stream().filter(s->s.getSalary()>=11000).sorted().forEach(System.out::println);
    }
}
class Staff implements Comparable<Staff>{
    private String name;
    private int age;
    private int salary;

    public Staff() {
    }

    public Staff(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    @Override
    public String toString() {
        return "Staff{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Staff staff = (Staff) o;
        return age == staff.age && salary == staff.salary && Objects.equals(name, staff.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, salary);
    }

    @Override
    public int compareTo(Staff o) {
        return Integer.compare(this.age, o.age);
    }
}
