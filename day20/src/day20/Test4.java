package day20;

import java.util.function.BiFunction;
import java.util.function.Supplier;

public class Test4 {
    public static void main(String[] args) {
        Supplier<Student> supplier = Student::new;
        System.out.println(supplier.get());
        BiFunction<String,Integer,Student> biFunction=Student::new;
        System.out.println(biFunction.apply("李白", 2));
    }
        }
class Student{
    String name;
    int age;

    public Student() {
        System.out.println("无参构造函数");
    }

    public Student(String name, int age) {
        System.out.println("有参构造函数");
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}
