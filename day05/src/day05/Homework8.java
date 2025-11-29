package day05;

import java.util.Scanner;

public class Homework8 {
    public static void main(String[] args) {
        //8、打印”米”字形
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                if(i==(num+1)>>1||j==(num+1)>>1||i+j==(num+1)||i==j){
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
