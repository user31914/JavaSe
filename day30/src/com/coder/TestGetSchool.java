package com.coder;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class TestGetSchool {
    public static void main(String[] args) throws Exception {
        Class<School> schoolClass = School.class;
        Anno6 an = schoolClass.getAnnotation(Anno6.class);
        String className = an.className();
        String field=an.field();
        String value=an.value();

        Class<?> aClass = Class.forName(className);
        Constructor<?> constructor = aClass.getConstructor();
        Object obj = constructor.newInstance();
        System.out.println(field);
        Field field1 = aClass.getDeclaredField(field);
        field1.setAccessible(true);
        field1.set(obj, value);
        System.out.println(obj);


    }
}
