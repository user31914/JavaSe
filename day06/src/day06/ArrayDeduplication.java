package day06;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayDeduplication {
    public static void main(String[] args) {
        //数组去重{1,2,3,4,2,1,3,5,6,9,5}返回出来的结果{1,2,3,4,5,6,9}\
        int[]arr={1,2,3,4,2,1,3,5,6,9,5};
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(!isRepeat(arr[i],list)){
                list.add(arr[i]);
            }
        }
        int []newArr=new int[list.size()];
        for(int i=0;i<list.size();i++){
            newArr[i]=list.get(i);
        }
        Arrays.sort(newArr);
        System.out.print("去重后的结果:");
        for(int i:newArr){
            System.out.print(i+" ");
        }
    }
    public static boolean isRepeat(int num, ArrayList<Integer> list) {
         for (int i = 0; i < list.size(); i++) {
             if (num == list.get(i)) {
                 return true;
             }
         }
         return false;
    }
    }

