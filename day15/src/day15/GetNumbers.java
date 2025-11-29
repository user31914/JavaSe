package day15;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class GetNumbers {
    public static void main(String[] args) {
        System.out.println("请输入一行数字，数字之间用逗号隔开:");
        Scanner sc = new Scanner(System.in);
        String number=sc.nextLine();
        System.out.println("输入的数字是：");
        String []numbers=number.split(",");
        System.out.println("数字乘以10后，保留两位数是：");
        for(int i=0;i<numbers.length;i++){
            if(i==numbers.length-1) {
                System.out.println(roundNum(numbers[i]));
            }
            else {
                System.out.print(roundNum(numbers[i])+",");
            }
        }

    }
    public static BigDecimal roundNum(String num) {
        BigDecimal bd = new BigDecimal(num);
        bd=bd.multiply(new BigDecimal(100));
        bd=bd.divide(new BigDecimal(10),2, RoundingMode.UP);
        return bd;
    }
}
