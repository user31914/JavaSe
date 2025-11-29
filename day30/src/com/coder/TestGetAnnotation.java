package com.coder;

import java.lang.reflect.Method;

public class TestGetAnnotation {
    public static void main(String[] args) throws NoSuchMethodException {
        Class<Team> teamClass = Team.class;

        Method method = teamClass.getDeclaredMethod("test");
        System.out.println(method.getName());
//        Annotation[] annotations = declaredMethod.getAnnotations();
//        for (Annotation annotation : annotations) {
//            System.out.println(annotation);
//        }
        Anno3 annotation = method.getAnnotation(Anno3.class);
        String value = annotation.value();
        System.out.println(value);

    }
}
