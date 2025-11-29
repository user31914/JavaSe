package day22;

import java.util.Arrays;
import java.util.List;

public class Test4 {
    public static void main(String[] args) {
//        Stream<Integer> s=Stream.of(1,2,3,4,5);
//        //求和
//        Optional<Integer> reduce = s.reduce(Integer::sum);
//        System.out.println(reduce.get());
//        Integer reduce = s.reduce(0, Integer::sum);//给初始值
//        System.out.println(reduce);
//
//        //求乘积
//        System.out.println(s.reduce((x, y) -> x * y).get());
//        System.out.println(s.reduce(1,(x, y) -> x * y));//给定初始值
        List<Hero> list= Arrays.asList(new Hero("李白",8000),new Hero("张飞",10000),
                new Hero("小乔",6000));
       System.out.println(list.stream().map(Hero::getBlood).reduce(Integer::sum).get());
        //System.out.println(list.stream().map(Hero::getBlood).reduce(Integer::max).get());
    }
}
