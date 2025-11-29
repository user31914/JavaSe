package day05;

import java.util.Scanner;

public class Homework1 {
    public static void main(String[] args) {
        //1、从键盘接收一个数字，判断是否是素数(大于1的自然数，
        // 除了1和本身，不再有其他因数的数字)  2  3  5  7  11
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num = sc.nextInt();
        while(num<=1){
                System.out.println("请重新输入：");
                num = sc.nextInt();
        }
        int x=0;
        int y=0;
        flag:for(int i = 2; i <= Math.sqrt(num); i++){
            for (int j = num; j >= Math.sqrt(num); j--){
                if(i*j == num){
                   x=i;
                   y=j;
                    break flag;
                }
            }
        }
        if(x*y!=0){
            System.out.println(num+"这个数不是素数");
        }
        else{
            System.out.println(num+"这个数是素数");
        }

    }
}
