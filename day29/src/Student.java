import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Student extends Person {
    private int grade;
     int id;
   protected String name;
    public int age;
    public Student(int id, String name, int age) {
        System.out.println("调用有参构造");
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public Student() {
        System.out.println("调用了无参构造方法");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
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

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
    public int add (int x,int y){
        return x+y;
    }
    public void keep2 (double y){
        System.out.println(((int) (y * 100 + 0.5) / 100d));
    }
    public void test() throws FileNotFoundException {
        FileInputStream fis=new FileInputStream("D:/aaa/hello.txt");
    }
    public void test1(String a,int b,double c) throws FileNotFoundException , IOException {}
}
