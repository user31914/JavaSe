package day22;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test11 {
    public static void main(String[] args) {
        Stream<Emp> stream = Stream.of(new Emp(10000, 23, "李白"),
                new Emp(12000, 26, "白居易"), new Emp(9000, 21, "李商隐"));
        //无参
//        String collect = stream.map(Emp::getName).collect(Collectors.joining());
//        System.out.println(collect);

        //一个参数，有连接符
//        String collect = stream.map(Emp::getName).collect(Collectors.joining("-"));
//        System.out.println(collect);

        //三个参数，一个连接符，一个前缀一个后缀
        String collect = stream.map(Emp::getName).collect(Collectors.joining("-", "[", "]"));
        System.out.println(collect);
    }
}
