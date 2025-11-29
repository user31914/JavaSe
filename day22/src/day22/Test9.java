package day22;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test9 {
    public static void main(String[] args) {
        Stream<Emp> stream = Stream.of(new Emp(10000, 23, "李白"),
                new Emp(12000, 26, "白居易"), new Emp(9000, 21, "李商隐"));
        Map<Boolean, List<Emp>> collect = stream.collect(Collectors.partitioningBy(e -> e.getSalary() >= 10000));
        collect.forEach((k, v) -> System.out.println(k + " : " + v));

    }
}
