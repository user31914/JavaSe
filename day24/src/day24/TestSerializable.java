package day24;

import java.io.*;

public class TestSerializable {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //test1();
                    test2();
    }
    public static void test2() throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream("D:/aaa/stu.hh");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Student s = (Student) ois.readObject();
        System.out.println(s);
    }
    public static void test1() throws IOException {
        FileOutputStream fos = new FileOutputStream("D:/aaa/stu.hh");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(new Student("张XX",25,"男","XX省"));

        fos.close();
        oos.close();
    }
}
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;
    private String gender;
    private String address;
    private int salary;

    public Student() {
    }

    public Student(String name, int age, String gender, String address) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", salary=" + salary +
                '}';
    }
}
