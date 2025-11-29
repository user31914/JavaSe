package day03;

import java.util.Scanner;

public class GetMinNum {
    public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);
             System.out.println("Enter three number:");
             int x = sc.nextInt();
             int y = sc.nextInt();
             int z = sc.nextInt();
        int temp=x<y?x:y;
        int min=temp<z?temp:z;
        System.out.println("三个数中最小的数是:"+min);

    }
}
