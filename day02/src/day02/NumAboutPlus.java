package day02;

import javax.sound.midi.Soundbank;
import java.util.Scanner;

public class NumAboutPlus {
    public static void main(String[] args) {
        //3、将程序2进行升级，完成四舍五入保留两位小数输出
        //如:   录入的是3.1415    保留后的结果是3.14
        //      录入的是3.1455    保留后的结果是3.15
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        String number = sc.nextLine();
        int index = getIndex(number);
        int sign=number.charAt(index+3)-'0';
        if(sign>=5){
            number = number.substring(0, index + 3);
            double num = Double.parseDouble(number);
            int tempNum=(int)(num*100)+1;
            System.out.println(tempNum);
            num=(double)tempNum/100;
            System.out.println( num);
        }
        else {
            number = number.substring(0, index + 3);
            double num = Double.parseDouble(number);
            System.out.println(num);
        }

    }
    public static int getIndex(String number) {
        for (int i = 0; i < number.length(); i++) {
            if (number.charAt(i) == '.') {
                return i;
            }
        }
        return -1;
    }
}
