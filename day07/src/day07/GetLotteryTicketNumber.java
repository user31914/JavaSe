package day07;

import java.util.Random;
import java.util.Scanner;

public class GetLotteryTicketNumber {
    public static void main(String[] args) {
//        3.定义一个方法，可接受彩票类型(3D彩票或5D彩票)和购买注数，返回彩票号码
//        3D彩票:由3个数字组成，0-9的数字，可重复
//        2 3 4
//        1 2 3
//        5D彩票:由5个数字组成,  0-9的数字，可重复  2 2 4 6 9
        Scanner sc = new Scanner(System.in);
        System.out.println("*************欢迎来到彩票系统*************");
        System.out.println("可接受彩票类型有：3D彩票  5D彩票");
        System.out.println("请输入你想要购买彩票的类型：");
        String type = sc.next();
        System.out.println("请输入你想要购买彩票的注数：");
        int num = sc.nextInt();
        getNumber(type, num);
    }

    public static void getNumber(String type, int num) {
        Random r = new Random();
        if ("3D彩票".equals(type)) {
            int[][] arr = new int[num][3];
            for (int i = 0; i < num; i++) {
                for (int j = 0; j < 3; j++) {
                    arr[i][j] = r.nextInt(10);
                }
            }
            System.out.println("您购买了" + num + "注" + type + "类型的彩票，号码为：");
            for (int i = 0; i < num; i++) {
                System.out.print("第" + (i + 1) + "注:");
                for (int j = 0; j < 3; j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        } else if ("5D彩票".equals(type)) {
            int[][] arr = new int[num][5];
            for (int i = 0; i < num; i++) {
                for (int j = 0; j < 5; j++) {
                    arr[i][j] = r.nextInt(10);
                }
            }
            System.out.println("您购买了" + num + "注" + type + "类型的彩票，号码为：");
            for (int i = 0; i < num; i++) {
                System.out.print("第" + (i + 1) + "注:");
                for (int j = 0; j <5; j++) {
                    System.out.print(arr[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("输入有误！");
        }
    }

}