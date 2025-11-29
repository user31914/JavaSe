package day22;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Test6 {
    public static void main(String[] args) {
        List<Emp>list= Arrays.asList(new Emp(11000,23,"李白"),
                new Emp(14000,29,"白居易"),
                new Emp(13000,29,"杜甫"));
        //按年龄进行升序排序，再按照工资升序排序
//        list.stream().sorted(Comparator.comparingInt(Emp::getAge).thenComparing(Emp::getSalary))
//                .forEach(System.out::println);
        //按照年龄升序排序，在按照工资降序
        list.stream().sorted((o1, o2) -> {
            int compare = Integer.compare(o1.getAge(), o2.getAge());
             if(compare==0){
                 return o2.getSalary()-o1.getSalary();
             }
             else{
                 return compare;
             }
        }).forEach(System.out::println);
    }
}
class Emp{
    private String name;
    private int age;
    private int salary;

    public Emp() {
    }

    public Emp(int salary, int age, String name) {
        this.salary = salary;
        this.age = age;
        this.name = name;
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Emp emp = (Emp) o;
        return age == emp.age && salary == emp.salary && Objects.equals(name, emp.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, salary);
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}
