package day20.HomeWork1;

import java.util.function.BiFunction;

public class GetNumber {
    public static void main(String[] args) {
        //1.使用jdk内置函数式接口，对两个整数进行相关运算，最后返回一个整数


        //两个数相加
        BiFunction<Integer, Integer, Integer> func1 = Integer::sum;
        System.out.println("两个数相加:"+func1.apply(10, 20));

        //两个数相减
        BiFunction<Integer, Integer, Integer> func2 = ( i1,  i2)->i1-i2;
        System.out.println("两个数相减:"+func2.apply(20, 10));

        //两个数相乘
        BiFunction<Integer, Integer, Integer> func3 = ( i1,  i2)->i1*i2;
        System.out.println("两个数相乘:"+func3.apply(20, 10));

        //两个数相除
        BiFunction<Integer, Integer, Integer> func4 = ( i1, i2) -> {
            try {
                return i1 / i2;
            } catch (ArithmeticException e) {
                System.out.println("除数不能为0");
            }
            return -1;
        };
        System.out.println("两个数相除:"+func4.apply(20, 10));

        //两个数取模
        BiFunction<Integer, Integer, Integer> func5=(i1,i2)->i1%i2;
        System.out.println("第一个数对第二个数取模为:"+func5.apply(20, 10));

        //返回两个数中较大的一个
        BiFunction<Integer, Integer, Integer> func6 = Integer::max;
        System.out.println("返回两个数较大的一个:"+func6.apply(20, 10));

        //返回两个数中较大的一个
        BiFunction<Integer, Integer, Integer> func7 = Integer::min;
        System.out.println("返回两个数较大的一个:"+func7.apply(20, 10));



    }
}
