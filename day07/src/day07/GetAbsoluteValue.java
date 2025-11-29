package day07;
import java.util.Scanner;
public class GetAbsoluteValue {
    public static void main(String[] args) {
        //2.定义一个方法，求一个整数的绝对值
    Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个整数:");
        int a = sc.nextInt();
        System.out.println("这个数的绝对值是："+abs(a));
    }
    public static int abs(int num){
        if(num<0){
            return num*(-1);
        }
        else{
            return num;
        }
    }
}
