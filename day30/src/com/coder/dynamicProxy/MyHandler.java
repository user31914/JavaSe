package com.coder.dynamicProxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class MyHandler implements InvocationHandler {
      private Object target;
      public MyHandler(Object target) {
          this.target = target;
      }
    /**
     *
     * @param proxy JDK创建的代理对象，无需赋值
     * @param method 目标类中的方法，jdk提供拦截的目标类正在调用方法
     * @param args 目标类中方法的参数
     * @return  调用方法后的返回值结果
     * @throws Throwable
     */
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if(checkPermission()){
            Object invoke = method.invoke(target, args);
            log();
            return invoke;
        }
        return null;
    }
    private boolean checkPermission(){
        System.out.println("校验权限");
        return true;
    }
    private void log(){
        System.out.println("处理日志");
    }

}
