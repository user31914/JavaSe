package day20.HomeWork3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Supplier;

public class GetRandomArray2 {
    public static void main(String[] args) {
        Supplier<List<Integer>> supplier = GetRandomArray2::getRandomArray;
        System.out.println("随机获取的10个100以内的数的集合:" + supplier.get());

        Function<List<Integer>, List<Integer>> function = GetRandomArray2::literList;
        System.out.println("过滤后的集合:" + function.apply(supplier.get()));
    }

    public static List<Integer> getRandomArray() {
        List<Integer> list = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            list.add(new Random().nextInt(100));
        }
        return list;
    }
    public static List<Integer> literList(List<Integer> integers) {
        List<Integer> list1 = new ArrayList<>();
        for(Integer i : integers){
            if(i % 2 == 0){
                list1.add(i);
            }
        }
        return list1;
    }
}



