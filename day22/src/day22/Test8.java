package day22;

import java.util.stream.Stream;

public class Test8 {
    public static void main(String[] args) {
        Stream<Emp> stream = Stream.of(new Emp(10000, 23, "李白"),
              new Emp(12000, 26, "白居易"), new Emp(9000, 21, "李商隐"));
//        Long collect = stream.count();
//        System.out.println(collect);


        //System.out.println(stream.collect(Collectors.maxBy(Comparator.comparing(Emp::getSalary))));
        //System.out.println(stream.max(Comparator.comparing(Emp::getSalary)).get());

//        System.out.println(stream.collect(Collectors.minBy(Comparator.comparing(Emp::getSalary))));
//        System.out.println(stream.min(Comparator.comparing(Emp::getSalary)).get());

//        System.out.println(stream.collect(Collectors.summingInt(Emp::getSalary)));
//        stream.mapToInt(Emp::getSalary).sum();

        //System.out.println(stream.collect(Collectors.averagingInt(Emp::getSalary)));
        System.out.println(stream.mapToDouble(Emp::getSalary).average().getAsDouble());

//        IntSummaryStatistics collect = stream.collect(Collectors.summarizingInt(Emp::getSalary));
//        System.out.println(collect.getAverage());
//        System.out.println(collect.getCount());
//        System.out.println(collect.getMin());
//        System.out.println(collect.getMax());
//        System.out.println(collect.getSum());

//        IntSummaryStatistics is = stream.mapToInt(Emp::getSalary).summaryStatistics();
//        System.out.println(is.getAverage());
//        System.out.println(is.getMax());
//        System.out.println(is.getMin());
//        System.out.println(is.getSum());
//        System.out.println(is.getCount());
    }
}
