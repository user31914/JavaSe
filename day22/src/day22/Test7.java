package day22;

import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;
public class Test7 {
    public static void main(String[] args) {
        Stream<Integer> s = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
//
//        Stream<Emp> stream = Stream.of(new Emp(10000, 23, "李白"),
//                new Emp(12000, 26, "白居易"), new Emp(9000, 21, "李商隐"));
//        Map<String, Emp> collect = stream.filter(e -> e.getSalary() > 10000).collect(Collectors.toMap(Emp::getName, e -> e));
//        collect.forEach((k, v) -> System.out.println(k + ":" + v));
        //toList
//        List<Integer> collect = s.filter(x -> x % 2 == 0).collect(Collectors.toList());
//     collect.forEach(System.out::println);

        //toSet
//        Set<Integer> collect = s.filter(x -> x%2==1).collect(Collectors.toSet());
//        collect.forEach(System.out::println);

        //toMap
//    Map<String ,Emp>map= stream.filter(e->e.getSalary() >=10000).collect(Collectors.toMap
//    (Emp::getName, e->e));
//map.forEach((k,v)->System.out.println(k+":"+v));

        Stream<String>stream =Stream.of("aa","hh","csn");

        ArrayList<String> collect = stream.collect(Collectors.toCollection(ArrayList::new));
        collect.forEach(System.out::println);
    }
}
