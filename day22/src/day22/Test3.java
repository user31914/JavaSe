package day22;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test3 {
    public static void main(String[] args) {
        //maxAndMin();
        //sumAndAvg();
       // summary();
        range();

    }
    public static void range() {
        System.out.println(IntStream.rangeClosed(1, 100).sum());//求1-100的和
        System.out.println(IntStream.range(1,100).sum());//求1-99的和，不包括100
        
        //boxed将数值流转换成普通流
        IntStream.rangeClosed(1, 100).boxed();
    }
    public static void summary(){
        IntSummaryStatistics x = Stream.of("12", "13", "14", "15").mapToInt(Integer::valueOf).summaryStatistics();
        System.out.println(x.getAverage());
        System.out.println(x.getMax());
        System.out.println(x.getMin());
        System.out.println(x.getSum());
        System.out.println(x.getCount());
    }
    public static void sumAndAvg(){
        List<Integer>list= Arrays.asList(12,23,34,43,32,21,9,56,78,21);
        int sum = list.stream().mapToInt(Number::intValue).sum();
        System.out.println(sum);
        long count = list.stream().mapToInt(Number::intValue).count();
        System.out.println(count);
        System.out.println(list.stream().mapToInt(Number::intValue).average().getAsDouble());
    }
    public static void maxAndMin() {
        List<Integer>list= Arrays.asList(12,23,34,43,32,21,9,56,78,21);
        OptionalInt max = list.stream().mapToInt(Number::intValue).max();
        System.out.println(max.getAsInt());
        OptionalInt min = list.stream().mapToInt(Number::intValue).min();
        System.out.println(min.getAsInt());
    }
}
