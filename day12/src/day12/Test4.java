package day12;

public class Test4 {
    public static void main(String[] args)  {
        student s=  new student("李白",5);
        try {
            test(s);
        } catch (AgeException e) {
            e.printStackTrace();
        }
    }
    public static void test(student s) throws AgeException {
        if(s.getAge()>12||s.getAge()<6){
            throw new AgeException();
        }
        System.out.println("执行了打印语句吗");
    }
}
class student{
    String name;
    int age;

    public student(String name, int age) {
        this.name = name;
        this.age = age;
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
}
