package day13;

import java.util.Scanner;

public class UserRegistration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------用户注册界面--------------");
        System.out.println("请输入注册的名字，名字只能是英文字母");
        String userName =" ";
        String userPassword =" ";
        while (true) {
            String name = sc.next();
            boolean alphabet = true;
            char[] names = name.toCharArray();
            for (int i = 0; i < names.length; i++) {
                if (!((names[i] >= 'A' && names[i] <= 'Z')||(names[i] >= 'a' && names[i] <= 'z'))) {
                    alphabet = false;
                    break;
                }
            }
            if (!alphabet) {
                System.out.println("输入的名字不符合要求，重新输入！");
            } else {
                userName=name;
                break;
            }

        }

        System.out.println("请输入注册的密码，密码应包含数字和大小写字母");
        while (true) {
            String password = sc.next();
            boolean number = false;
            boolean up = false;
            boolean low = false;
            char[] names = password.toCharArray();
            for (int i = 0; i < names.length; i++) {
                if (Character.isDigit(names[i])) {
                    number = true;
                } else if (Character.isUpperCase(names[i])) {
                    up = true;
                } else if (Character.isLowerCase(names[i])) {
                    low = true;
                } else {
                    continue;
                }
            }
            if (number && up && low) {
                userPassword = password;
                break;
            } else {
                System.out.println("输入的密码不符合要求，请重新输入！");
            }
        }
        System.out.println("恭喜您注册成功！");
        System.out.println("您注册的用户名字和密码是：");
        System.out.println("名字："+userName);
        System.out.println("密码: "+userPassword);

    }
}
