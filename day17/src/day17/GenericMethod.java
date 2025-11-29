package day17;

public class GenericMethod {
    public<E> void method1(E e) {
        System.out.println(e.toString());
    }
    public<E> E method2(E e) {
        return e;
    }

    public GenericMethod() {
    }
}
class Student{
    String name;
    int age;

    public Student(String name, int age) {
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
class Teacher {
    String name;
    String gender;
    public Teacher(String name, String gender) {
        this.name = name;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                '}';
    }
}