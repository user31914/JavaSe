package com.coder;

public class TestStudent {
    //@SuppressWarnings("static-access")
    //@SuppressWarnings({"deprecation","static-access"})
    @SuppressWarnings("all")
    public static void main(String[] args) {
        Student s1 = new Student();
       int i=s1.calcScore(new int[]{1,2,3});
        System.out.println(i);


        s1.method();
    }
}
