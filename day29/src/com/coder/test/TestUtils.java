package com.coder.test;

public class TestUtils {
    public static void main(String[] args) throws Exception {
//        int sum=(int)Utils.getReturnValue("com.coder.test.MathTest","add",new Object[]{10,20},int.class,int.class);
//        System.out.println(sum);
                 Person p =(Person) Utils.getReturnValue("com.coder.test.Person", "name",String.class, "李白");
        System.out.println(p);

//        Person returnValue = (Person)Utils.getReturnValue("com.coder.test.Person", new String[]{"name", "age"}, new Object[]{"李白", 20});
//        System.out.println(returnValue);
    }
}
class MathTest{
    public int add(int a, int b){
        return a+b;
    }
}
class Person{
    private String name;
    private int age;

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
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}