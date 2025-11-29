package day04;
import java.util.Scanner;

public class Homework3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入两个浮点数:");
        float f1=sc.nextFloat();
        float f2=sc.nextFloat();
        float f3=f1+f2;
        int sum=(int)(f3*10);
        int g=sum%10;
        if(g==0){
            System.out.println("两个浮点数计算结果是："+(int)f3);
        }
        else{
            System.out.println("两个浮点数计算结果是："+f3);
        }

    }
}
