package day22;

import java.util.Arrays;
import java.util.List;

public class Test1 {
    public static void main(String[] args) {
//        List<Double> list= Arrays.asList(3.145,13.141,6.859,7.324);
//        list.stream().map(Test1::getRound).forEach(System.out::println);
        List<Hero>list2=Arrays.asList(new Hero("李白",8000),new Hero("张飞",10000),
                new Hero("小乔",6000));
//        list2.stream().map(Hero::getName).forEach(System.out::println);
//        List<String>nameList=list2.stream().map(Hero::getName).collect(Collectors.toList());

       addBlood(list2);
    }
    public static double getRound(double num){
        return (int)(num*100+0.5)/100d;
    }
    public static void addBlood(List<Hero> list){
//        list.stream().map(h->{
//            h.setBlood(h.getBlood()+1000);
//            return h;
//        }).forEach(System.out::println);

        list.stream().map(h->{
            Hero hero=new Hero();
            hero.setBlood(h.getBlood()+1000);
            return hero;
        }).forEach(System.out::println);

        System.out.println("----------------------------");
        list.stream().forEach(System.out::println);
    }
}
