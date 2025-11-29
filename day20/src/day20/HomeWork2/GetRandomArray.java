package day20.HomeWork2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class GetRandomArray {
    public static void main(String[] args) {
        Supplier<List<Integer>> supplier = GetRandomArray::getRandomArray;
        System.out.println("随机获取的10个100以内的数的集合:"+ supplier.get());
    }
 public static List<Integer> getRandomArray(){
     List<Integer> list = new ArrayList<>();
     Random random = new Random();
     for (int i = 0; i < 10; i++) {
         list.add(random.nextInt(100));
     }
     return list;
 }
}
