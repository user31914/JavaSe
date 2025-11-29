package day08.HomeWork3;

import java.util.Scanner;
public class TestSystem {
    public static void main(String[] args) {
        System.out.println("------------欢迎来到停车场收费系统---------");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您的车型: 大型车 小型车");
        String carBrand = sc.next();
        System.out.println("请输入起始的时间:");
        int startHour = sc.nextInt();
        int startMinute = sc.nextInt();
        System.out.println("请输入结束的时间:");
        int endHour = sc.nextInt();
        int endMinute = sc.nextInt();
        Car car = new Car(carBrand, startHour, startMinute, endHour, endMinute);
        TollSystem ts = new TollSystem();
        ts.calParkingFees(car);
    }
}
