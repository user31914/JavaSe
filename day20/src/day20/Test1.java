package day20;

import java.util.function.Predicate;

public class Test1 {
    public static void main(String[] args) {
//        Consumer<Integer> c=(Integer o) -> System.out.println("消费"+o+"元");
//            c.accept(1000);

//        Supplier <String>supplier = ()-> "hello";
//        System.out.println(supplier.get());

        //第一个参数是抽象函数返回值类型，第二个参数是抽象方法参数类型
//        Function<Double,Integer> f = ( o)-> o.intValue();

        Predicate<Integer> predicate=( o)-> {
                if(o>100){
                    return true;
                }
                return false;
            };
        System.out.println(predicate.test(10));
    }




    }

