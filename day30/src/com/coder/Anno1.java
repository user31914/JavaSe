package com.coder;

//自定义注解上面放有元注解
public @interface Anno1 {
    String method1() default "hello";
    int method2();
    en method3();
    anno2 method4();
    String[] method5();
    Class method6();
}
enum en{
    MAN,WOMEN;
}
@interface anno2{}