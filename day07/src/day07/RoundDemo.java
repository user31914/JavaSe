package day07;

import java.util.Scanner;

public class RoundDemo {
    public static void main(String[] args) {
        //1.定义一个方法，实现将一组浮点数，四舍五入取2位小数
        //   {3.1415,5.6789,4.523,7.658}    {3.14,5.68,4.52,7.66}
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入数组的长度:");
        int length = sc.nextInt();
        System.out.println("请输入一组浮点数:");
        float []arr = new float[length];
        for (int i = 0; i < length; i++) {
            arr[i] = sc.nextFloat();
        }
        System.out.print("四舍五入之前:");
        for (int i = 0; i < length; i++) {
            System.out.print(arr[i] + " ");
        }
         System.out.println();
        System.out.print("四舍五入之后:");
        for (int i = 0; i < length; i++) {
            float temp = round(arr[i]);
            System.out.print(temp + " ");
        }
    }
    public static float round(float f) {
        int num=(int)(f*1000);
        int g=num%10;
        if(g>=5){
           num=(num/10)+1;
           float temp=(float)num/100;
           return temp;
        }
        else {
            num=num/10;
            return (float)num/100;
        }
    }
}
