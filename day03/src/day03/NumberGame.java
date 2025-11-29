package day03;

import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入非0的一位数:");
        int x = sc.nextInt();
        int y=x*9;
        int z=0;
        if(y>=10&&y<100){
            int s=y/10;
            int g=y%10;
            z=s+g;
        }
        else if(y>=1&&y<10){
            z=y;
        }
        z=z*27+7;
        System.out.println("输出你的姓名是:"+z);
    }
}
