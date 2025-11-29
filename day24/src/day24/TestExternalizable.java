package day24;

import java.io.*;

public class TestExternalizable {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Emp emp = new Emp();
        emp.setName("李白");
        emp.setAge(25);
        emp.setGender("男");
        emp.setSalary(5000);

        ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("D:/aaa/emp.hh"));
        oos.writeObject(emp);

        ObjectInputStream ois=new ObjectInputStream(new FileInputStream("D:/aaa/emp.hh"));
            Emp e=(Emp) ois.readObject();
        System.out.println(e);
    }
}
class Emp implements Externalizable {
    private String name;
    private int age;
    private String gender;
    private int salary;

    public Emp() {
        //System.out.println("无参构造！");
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

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", salary=" + salary +
                '}';
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
         out.writeUTF(name);
         out.writeInt(age);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
            name = in.readUTF();
            age = in.readInt();
    }
}