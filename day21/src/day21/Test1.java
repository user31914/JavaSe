package day21;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Test1 {
    public static void main(String[] args) {
        List<Integer>list1= Arrays.asList(5,9,12,35,25,19);
//        Optional<Integer> max = list1.stream().max(Integer::compareTo);
//        if(max.isPresent()){
//            System.out.println(max.get());
//        }

//        Optional<Integer> min = list1.stream().min(Integer::compareTo);
//        if(min.isPresent()){
//            System.out.println(min.get());
//        }
        List<Hero> heroes = new ArrayList<Hero>();
        heroes.add(new Hero("亚瑟",14000));
        heroes.add(new Hero("张飞",16000));
        heroes.add(new Hero("张飞",16000));
        heroes.add(new Hero("姜子牙",5000));
        System.out.println(heroes.stream().filter(hero->hero.getName().length()==2).count());

    }
}
