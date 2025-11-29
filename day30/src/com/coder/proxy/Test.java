package com.coder.proxy;

public class Test {
    public static void main(String[] args) {
        Court court=new Lawyer(new Defendant());
        court.test();
    }

}
