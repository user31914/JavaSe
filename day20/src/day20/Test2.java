package day20;

import java.util.function.Supplier;

public class Test2 {
    public static void main(String[] args) {
//        List<Integer> list = Arrays.asList(1,5,9,7,6,4,15,12);
//        list.sort(Integer::compareTo);
//        for (Integer i : list) {
//            System.out.println(i);
//        }

        Supplier<Integer> supplier =new X()::test;
        System.out.println(supplier.get());//10
    }
}
class X{
    public int  test(){
        return 10;
    }
}