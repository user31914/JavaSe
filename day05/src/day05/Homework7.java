package day05;

import java.util.Scanner;

public class Homework7 {
    public static void main(String[] args) {
        //7、打印”Z”字形
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
               if(i==1||i==num||(i+j)==num+1){
                   System.out.print("* ");
               }
               else{
                   System.out.print("  ");
               }
            }
            System.out.println();
        }
    }
}
