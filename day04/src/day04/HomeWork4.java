package day04;

import java.util.Scanner;

public class HomeWork4 {
    public static void main(String[] args) {
        //从键盘接收一个年份和月份，判断该月份的最大天数
        //(考虑闰年和平年的问题)
        //闰年算法：能被4整除，不能被100整除，或者能被400整除
        Scanner sc = new Scanner(System.in);
        System.out.println("输入一个年份和月份：");
        int year = sc.nextInt();
        int month = sc.nextInt();
        boolean isLeapYear = (year % 4 == 0)&&(year % 100 != 0 || year % 400 == 0);
        if (isLeapYear&&month==2) {
            System.out.println("该月最大天数为29天");
        }
        else{
            if(month==1||month==3||month==5||month==7||month==8||month==10||month==12){
                System.out.println("该月最大天数为31天");
            }
            else if(month==2){
                System.out.println("该月最大天数为28天");
            }
            else {
                System.out.println("该月最大天数为30天");
            }
        }

    }
}
