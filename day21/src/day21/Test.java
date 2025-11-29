package day21;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
//        List<String> list= Arrays.asList("AA","BB","CC");
//        Stream<String> stream = list.stream();
        //stream.forEach(System.out::println);

//        String[]strings= {"AA","BB","CC"};
//        Stream<String> stream2 = Arrays.stream(strings);
//
//        Stream<String> stream3 = Stream.of("AA","BB","CC");
//        stream3.forEach(System.out::println);
//
//        Stream<Integer> stream4 = Stream.iterate(0,x->x+2);
//        stream4.limit(10).forEach(System.out::println);

//        Stream<String>stream5=Arrays.stream(new String[]{"AA","BB","CC"});
//        Stream<String>stream6=Arrays.stream(new String[]{"DD","EE","FF"});
//        Stream<String> stream7=Stream.concat(stream5,stream6);
//        stream7.forEach(System.out::println);

        //过滤基本数据类型
//        List<Integer>list1=Arrays.asList(5,9,12,8,20,36,49);
//       list1.stream().filter(x->x>20).forEach(System.out::println);

        //引用数据类型
      // List<Hero>list2=new ArrayList<>();
//       list2.add(new Hero("亚瑟",14000));
//        list2.add(new Hero("张飞",16000));
//        list2.add(new Hero("张飞",16000));
//        list2.add(new Hero("姜子牙",5000));
        //list2.stream().filter(Hero->Hero.getName().length()==2&&Hero.getBlood()<=15000).forEach(System.out::println);

        //截断，跳过，去重操作
        List<Hero> heroes = new ArrayList<Hero>();
        heroes.add(new Hero("亚瑟",14000));
        heroes.add(new Hero("张飞",16000));
        heroes.add(new Hero("张飞",16000));
        heroes.add(new Hero("姜子牙",5000));
        heroes.stream().filter(hero->hero.getName().length()==2)
                //.limit(2) 截取两个
                //.skip(1)跳过一个
                .distinct()
                .forEach(System.out::println);
    }
}
