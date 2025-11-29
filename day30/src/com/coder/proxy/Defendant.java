package com.coder.proxy;

public class Defendant implements Court{
    @Override
    public void test() {
        System.out.println("我没有犯罪");
    }
}
