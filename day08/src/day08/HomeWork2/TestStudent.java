package day08.HomeWork2;

public class TestStudent {
    public static void main(String[] args) {
        Student s = new Student("李白",17);
        Management m = new Management();
        System.out.println(s.getAge()+s.getName()+"是否可以上网:"+m.checkStuAge(s));
    }
}
