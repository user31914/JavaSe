package day07;

import java.util.Scanner;

public class DecideDemo {
    public static void main(String[] args) {
        //5.定义一个方法，判断给定的国家，是否是联合国常任理事国
        //联合国常任理事国:中国、美国、俄罗斯、英国、法国
        String[] arr = {"中国", "美国", "俄罗斯", "英国", "法国"};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要判定的国家:");
        String countryName = sc.next();
        boolean flag = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(countryName)) {
                flag = true;
                break;
            }
        }
        System.out.println(countryName+"是否是联合国常任理事国:"+flag);
    }
}
