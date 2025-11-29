package com.coder.proxy;

public class Lawyer implements Court{
 Defendant defendant;

    public Lawyer(Defendant defendant) {
        this.defendant = defendant;
    }

    @Override
    public void test() {
        test1();
        defendant.test();
        test2();
    }
    public void test1(){
        System.out.println("收集证据");
    }
    public void test2(){
        System.out.println("进行辩护");
    }
}
