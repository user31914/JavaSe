package day12;

import java.util.InputMismatchException;
import java.util.Scanner;
public class CelsiusDemo {
    public static void main(String[] args) {
        //1、从键盘接收一个摄氏温度，转换成华氏温度显示，公式为 华氏温度=摄氏温度*1.8+32，注意异常处理
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个摄氏温度:");
        int  celsius=0;
        try{
            celsius= sc.nextInt();
        }catch(InputMismatchException e){
            System.out.println("输入数据错误");
            return;
        }
         double Fahrenheit= celsius*9/5+32;
         System.out.println(celsius+"摄氏度转换成华氏摄氏度是"+Fahrenheit+"华氏摄氏度");
    }
}
