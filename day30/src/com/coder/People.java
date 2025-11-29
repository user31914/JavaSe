package com.coder;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

@Anno5
public class People {
    @Anno5
    public void test(){}
    public static void main(String[] args) throws NoSuchMethodException {
        Class<Man> manClass = Man.class;
        //Annotation []declaredAnnotation = manClass.getDeclaredAnnotations();
//        Annotation []declaredAnnotation=manClass.getAnnotations();
//        for (Annotation annotation : declaredAnnotation) {
//            System.out.println(annotation);
//        }
        Method test = manClass.getMethod("test");
        Annotation annotation[] = test.getAnnotations();
        for (Annotation annotation1 : annotation) {
            System.out.println(annotation1);
        }
    }
}

class Man extends People {
 public void test(){}
}
