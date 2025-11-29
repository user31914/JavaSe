package day20;

import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.Function;

public class Test5 {
    public static void main(String[] args) {
        Function<Integer, Integer[]> f = Integer[]::new;
        Integer[]arr=f.apply(10);
        Arrays.fill(arr,10);
        System.out.println(Arrays.toString(arr));
    }
}
class Y{
    public void test(String s){

    }
    public void test1(String s){
        Consumer <String>c=this::test;
    }
}
class z extends Y{
    public void test(String s){
        Consumer<String> c=super::test;
    }
}