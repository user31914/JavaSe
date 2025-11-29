package com.coder.test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Utils {
    //方法一：只要传入类名、方法名和参数数组，就能获取该方法的返回值
    public static Object getReturnValue(String className, String methodName, Object[] objects,Class<?>...params) throws Exception {

        Class<?> aClass = Class.forName(className);
        Method method = aClass.getDeclaredMethod(methodName, params);
        method.setAccessible(true);
        Object o = aClass.getDeclaredConstructor().newInstance();
        return method.invoke(o, objects);
    }
    //方法二：只要传入类名、属性名和属性值，就可以调用该属性的setXXX()方法为其赋值，
    // 并返回这个类的对象
    public static Object getReturnValue(String className, String field, Class<?>type,Object fieldValue) throws Exception {
        Class<?> aClass = Class.forName(className);
      StringBuffer sb=new StringBuffer();
      sb.append("set").append(field);
      sb.setCharAt(3,Character.toUpperCase(field.charAt(0)));
        Object o = aClass.getDeclaredConstructor().newInstance();
        System.out.println(sb.toString());
      aClass.getDeclaredMethod(sb.toString(), type).invoke(o, fieldValue);
      return o;

    }
//方法三：只要传入类名、属性数组和属性值数组，就可以为该类的给定属性赋值，并返回这个类的对象
    public static Object getReturnValue(String className, String[]fields,Object[]fieldValues) throws Exception {
        Class<?> aClass = Class.forName(className);
        Object o = aClass.getDeclaredConstructor().newInstance();
        for (int i = 0; i < fields.length; i++) {
            Field declaredField = aClass.getDeclaredField(fields[i]);
            declaredField.setAccessible(true);
            declaredField.set(o, fieldValues[i]);
        }
        return o;
    }
}
