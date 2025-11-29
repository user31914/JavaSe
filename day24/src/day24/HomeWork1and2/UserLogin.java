package day24.HomeWork1and2;

import java.io.*;
import java.util.Scanner;

public class UserLogin {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //users文件中存有以下账号：
        //huanghua 123456
        //zhangsan 123
        //lisi 1234
        File file =new File("D:/users");
     Scanner sc = new Scanner(System.in);
     System.out.println("请输入用户名: ");
     String username = sc.next();
        System.out.println("请输入用户密码:");
        String password = sc.next();
        if(!isExist(file,username)){
            System.out.println("用户不存在");
        }
        else{
            String userPassword = deserialize(file, username);
            if(password.equals(userPassword)){
                System.out.println("登录成功");
            }
            else{
                System.out.println("登录失败");
            }
        }
    }
    public static String deserialize(File file,String name) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream(new File(file,name));
        ObjectInputStream ois=new ObjectInputStream(fis);
               User u= (User)ois.readObject();
               ois.close();
               return u.getPassword();
        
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
