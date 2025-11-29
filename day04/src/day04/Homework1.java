package day04;

import java.util.Scanner;

public class Homework1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数字：");
        int number = sc.nextInt();
        if(number%3==0&&number%5==0){
            System.out.println("乒乓");
        }
        else if(number%3==0){
            System.out.println("乒");
        }
        else if(number%5==0){
            System.out.println("乓");
        }

        else{
            System.out.println("输出原数字:"+number);
        }
    }
}
