package day17;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class TestArrayList {
    public static void main(String[] args) {

        //遍历方式1
//        for (int i = 0; i < list.size(); i++) {
//            System.out.println(list.get(i));
//        }

        //遍历方式2
//        for(int a:list){
//            System.out.println(a);
//        }
        //遍历方式3:迭代器遍历
//        Iterator<Integer> iterator = list.iterator();
//        while(iterator.hasNext()){
//            System.out.println(iterator.next());
//        }
        List<Integer> list = new ArrayList<Integer>(10);
        list.add(1);
        list.add(2);
        list.add(3);
//        ListIterator it = list.listIterator();
//        it.add(4);
//        for(int a:list){
//            System.out.println(a);
//        }
//从前往后遍历
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }
//        System.out.println("----------------------------");
//        it=list.listIterator();
//        while (it.hasNext()) {
//            System.out.println(it.nextIndex()+"\t"+it.next());
//        }

        //从后往前遍历
        ListIterator <Integer> iterator = list.listIterator(list.size());
        while (iterator.hasPrevious()) {
            System.out.println(iterator.nextIndex()+"\t"+iterator.previous());
        }
    }
}
