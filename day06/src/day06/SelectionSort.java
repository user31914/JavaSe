package day06;

import java.util.Scanner;

public class SelectionSort {
    public static void main(String[] args) {
        //选择排序
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数组的长度:");
        int len = sc.nextInt();
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = sc.nextInt();
        }

        for(int i=0;i<arr.length-1;i++){
            int minIndex = i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[minIndex]>arr[j]){
                      minIndex = j;
                }
            }
            if(minIndex!=i){
                int temp=arr[i];
                arr[i]=arr[minIndex];
                arr[minIndex]=temp;
            }
            System.out.print("第"+(i+1)+"轮结束:");
            for(int n:arr){
                System.out.print(n+" ");
            }
            System.out.println(  );
        }

    }
}
