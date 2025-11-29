package day07;
import java.util.Arrays;
import java.util.Scanner;
public class CheckNumber {
    public static void main(String[] args) {
        //4.定义一个方法，查找一个整数数组中，是否包含给定值
        //{12,23,31,56,43,67}   31
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个给定值:");
        int number = sc.nextInt();
        System.out.println("请输入数组的长度:");
        int length = sc.nextInt();
        int[]arr = new int[length];
        System.out.println("请输入"+length+"个元素:");
        for (int i = 0; i < length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("数组:");
        for (int i = 0; i < length; i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println("是否包含"+number+":"+isExist(arr,number));
    }
    public static boolean isExist(int[]arr, int num) {
        Arrays.sort(arr);
        int left=0;
        int right=arr.length-1;
        while(left<right) {
            int mid = (left+right)>>1;
            if(arr[mid]>num) {
                right=mid-1;
            }
            else if(arr[mid]<num) {
                left=mid+1;
            }
            else{
               return true;
            }
        }
        return false;
    }
}
