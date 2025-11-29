package day24.HomeWork1and2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class UserRegistration {
    public static void main(String[] args) throws IOException {
        //1、完成用户注册功能：要求从键盘接收用户名和密码，将数据写入到users文件夹中，要求文件以用户名命名。
        // 如果文件夹中已存在该名字，则提示用户注册失败，否则，使用对象序列化方式，将用户信息存储到文件中。
        File file =new File("D:/users");
        file.mkdirs();
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入注册的用户名:");
        String name = sc.next();
        System.out.println("请输入注册的密码:");
        String password = sc.next();
        User user = new User(name,password);
        boolean exist = isExist(file, user.getUserName());
        if(exist){
            System.out.println("用户注册失败");
        }
        else{
            serialize(file,user);
        }
    }
    public static void serialize(File dest,User user) throws IOException {
        FileOutputStream fos=new FileOutputStream(new File(dest,user.getUserName()));
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        oos.writeObject(user);
        oos.close();
    }
    public static boolean isExist(File file,String name){
        File[] files = file.listFiles();
        for (File file1 : files) {
            if(file1.getName().equals(name)){
                return true;
            }
        }
        return false;
    }
}
