package day20.HomeWork4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;

public class TestStudent {
    public static void main(String[] args) {
        //4.创建一个学生类，属性包括姓名、年龄。使用构造方法引用，
        // 创建3个对象，加入到一个List集合。使用外部排序器和方法引用，按年龄升序排列
        BiFunction<String, Integer, Student> bf = Student::new;
        List<Student> students = new ArrayList<>();
        students.add(bf.apply("李白", 20));
        students.add(bf.apply("杜甫", 22));
        students.add(bf.apply("白居易", 18));
        System.out.println("排序之前-------------------:");
        students.forEach(System.out::println);

       // Collections.sort(students, ( o1, o2) ->o1.getAge() - o2.getAge());

        Collections.sort(students, Comparator.comparingInt(Student::getAge));

        System.out.println("排序之后-------------------:");
        students.forEach(System.out::println);

    }
}