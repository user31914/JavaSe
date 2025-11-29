package day06;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayDemo {
    public static void main(String[] args) {
        //1、判断一个数组是否有序
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数组的长度:");
        int len = sc.nextInt();
        int[] arr = new int[len];
        System.out.println("请输入数组的元素:");
        for (int i = 0; i < len; i++) {
            arr[i] = sc.nextInt();
        }
        boolean flag = isOrder(arr);
        System.out.println(Arrays.toString(arr)+"是否有序:"+flag);
    }

    public static boolean isOrder(int[] arr) {
        for (int i = 1; i < arr.length - 1; i++) {
            if (arr[i] > arr[i - 1] && arr[i] >arr[i + 1]) {
                return false;
            }
        }
        return true;
    }

}
