package day02;

import java.util.Scanner;

public class NumReverse {
    public static void main(String[] args) {
        //1、制作一个数字反转系统，从键盘接收任意一个三位整数，
        // 将数字百位十位个位反转输出
        //   如：录入的是   1 2 3    反转后的结果是  3 2 1
        Scanner sc = new Scanner(System.in);
        System.out.println("输入三位数:");
        int num = sc.nextInt();
        int a=num%10;
        num=num/10;
        int b=num%10;
        num=num/10;
        int c=num%10;
        System.out.println(a+" "+b+" "+c);
    }
}
