package day17;

public class GenericMethodTest {
    public static void main(String[] args) {
        GenericMethod gm=new GenericMethod();
        Student s=new Student("李白",20);
        gm.method1(s);

        Teacher t=new Teacher("杜甫","男");
        gm.method1(t);
    }
}
