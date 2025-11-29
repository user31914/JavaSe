package day02;

import java.util.Scanner;

public class NumAbout {
    public static void main(String[] args) {
        //2、制作一个保留两位小数系统，从键盘接收任意一个小数，保留两位小数输出(不考虑四舍五入情况)
        //        如： 录入的是 3.1415   保留后的结果是 3.14
        //        录入的是3.1455    保留后的结果是3.14
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        double num = sc.nextDouble();
        num = num * 100;
        int d=(int)num;
        double a=(double) d/100;
        System.out.println("About "+a);


    }


}
