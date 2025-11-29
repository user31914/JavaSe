package day22;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Test10 {
    public static void main(String[] args) {
        List<E> list = Arrays.asList(new E("李白", 35, "男", "测试部"),
                new E("白居易", 25, "男", "研发部"),
                new E("陆游", 30, "男", "研发部"),
                new E("李商隐", 26, "女", "测试部"),
                new E("李清照", 23, "女", "人事部")
        );
        //按部门分类
//        Map<String, List<E>> collect = list.stream().collect(Collectors.groupingBy(E::getDepartment));
//        collect.forEach((k,v)->{
//            System.out.println("key:"+k);
//            v.forEach(e->System.out.println(e));
//        });

        //按年龄分类
//        Map<String, List<E>> collect = list.stream().collect(Collectors.groupingBy(e -> {
//            if (e.getAge() >= 30) {
//                return "中年员工";
//            }
//            return "青年员工";
//        }));
//        collect.forEach((k,v)->{
//            System.out.println("k:"+k);
//            v.forEach(System.out::println);
//        });

        //先按部门分，再按性别分
        Map<String, Map<String, List<E>>> collect = list.stream().collect(Collectors.groupingBy
                (E::getDepartment, Collectors.groupingBy(E::getGender)));
        collect.forEach((k, v) -> {
            System.out.println("K:" + k);
            v.forEach((key, value) -> {
                        System.out.println("key" + key);
                        value.forEach(System.out::println);
                    }
            );
        });
    }
}

class E {
    private String name;
    private int age;
    private String gender;
    private String department;

    public E() {
    }

    public E(String name, int age, String gender, String department) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.department = department;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "E{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", department='" + department + '\'' +
                '}';
    }
}