package day20;

import java.util.function.Function;

public class Test3 {
    public static void main(String[] args) {
        String str="huanghua";
        Function<String,String>f=String::toUpperCase;
        System.out.println(f.apply(str));
    }
}
