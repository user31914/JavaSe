package com.coder.dynamicProxy;

import java.lang.reflect.Proxy;

public class TestMyHandler {
    public static void main(String[] args) {
//        UserService userService = new UserServiceImpl();
//        userService.save();
//        userService.delete();
         UserService us=new UserServiceImpl();
        Object o = Proxy.newProxyInstance(us.getClass().getClassLoader(),
                us.getClass().getInterfaces(), new MyHandler(us));
        UserService us1=(UserService)o;
        us1.save();
        System.out.println("---------------------");
        us1.delete();
    }
}
