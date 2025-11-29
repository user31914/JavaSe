package com.coder.HomeWork1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class TestAnnotation {
    public static void main(String[] args) throws Exception {
     //1.自定义注解，要求注解放在字段中，可以通过反射机制，将注解中的值给到字段中
        Class<Student> clazz = Student.class;

        //获得Student类中的id字段
        Field id = clazz.getDeclaredField("id");
        id.setAccessible(true);
        Anno annotation = id.getAnnotation(Anno.class);

        //获得Student类中的name字段
        Field name = clazz.getDeclaredField("name");
        name.setAccessible(true);
        Anno annotation1 = name.getAnnotation(Anno.class);

        Constructor<Student> constructor = clazz.getDeclaredConstructor();
        Student student = constructor.newInstance();
        id.set(student, annotation1.value());

        name.set(student, annotation.value());
        System.out.println(student);


    }
}
