package com.coder.HomeWork2;

import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Handler implements InvocationHandler {
    private Object target;
    public Handler(Object target) {
        this.target = target;
    }
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
          if(!verify()){
              System.out.println("登录失败，无法调用业务方法");
              return null;
          }
          if(target instanceof FinancialManagementModuleImpl){
              Object obj= method.invoke(target, args);
              StringBuffer sb=new StringBuffer();
              sb.append("操作用户是："+getUserName()+"\n");
              String time= DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
                      .format(LocalDateTime.now());
              sb.append("当前系统时间是"+time+"\n");
              sb.append("程序调用的方法是："+method.getName()+"\n");
              sb.append("调用的类名是："+target.getClass().getName()+"\n");
              BufferedWriter bw=new BufferedWriter(new OutputStreamWriter
                      (new FileOutputStream("D:/aaa/log.txt")));
              bw.write(sb.toString());
              System.out.println("完成日志处理");
              bw.close();
              return obj;
          }
           method.invoke(target, args);

        return null;
    }
    public String getUserName() throws NoSuchFieldException {

        Class clazz = target instanceof FinancialManagementModuleImpl?FinancialManagementModuleImpl.class:UserManagementImpl.class;
        Field userName = clazz.getDeclaredField("userName");
        userName.setAccessible(true);
        Anno annotation = userName.getAnnotation(Anno.class);
        return annotation.value();

    }
    public boolean verify() throws NoSuchFieldException {
        Class<?> userClass = target instanceof FinancialManagementModuleImpl?FinancialManagementModuleImpl.class:UserManagementImpl.class;
        if(target instanceof FinancialManagementModuleImpl){
            System.out.println("-------欢迎使用财务管理------");
        }
        else {
            System.out.println("-------欢迎使用用户管理------");
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入用户账号和密码:");
        System.out.println("账号：");
        String userName = scanner.next();
        System.out.println("密码：");
        String password = scanner.next();


        Field userName1 = userClass.getDeclaredField("userName");
        userName1.setAccessible(true);
        Anno annotation = userName1.getAnnotation(Anno.class);

        Field password1 = userClass.getDeclaredField("password");
        userName1.setAccessible(true);
        Anno annotation1 = password1.getAnnotation(Anno.class);
        if(userName.equals(annotation.value())&&password.equals(annotation1.value())){
            return true;
        }
        return false;
    }
}
