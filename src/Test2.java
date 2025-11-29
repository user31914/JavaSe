import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test2 {
    public static void main(String[] args) {
        //过滤偶数并求和
//        Stream<Integer> stream = Stream.of(1, 2, 3, 4, 5,
//                6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19);
//        Optional<Integer> reduce = stream.filter(i -> i % 2 != 0).reduce(Integer::sum);
//        System.out.println(reduce.get());
        
        //分组
        Stream<String> stream = Stream.of("lisi", "hh", "tjl", "zg", "fjy");
        Map<Integer, List<String>> collect = stream.collect(Collectors.groupingBy(String::length));
        collect.forEach((k, v) -> {
            System.out.println(k);
            System.out.println(v);
        });
    }
}
