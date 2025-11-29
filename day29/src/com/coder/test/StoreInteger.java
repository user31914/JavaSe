package com.coder.test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class StoreInteger {
    public static void main(String[] args) throws Exception {
        List<String>list=new ArrayList<String>();
        list.add("李白");
        list.add("杜甫");
        list.add("白居易");
        Class<? extends List> aClass = list.getClass();
        System.out.println("开始集合中数据为:"+list);
        //Field[] declaredFields = aClass.getDeclaredFields();
//        for (Field declaredField : declaredFields) {
//            System.out.println(declaredField.getName()+"\t"+declaredField.getModifiers());
//        }
        Field elementData=aClass.getDeclaredField("elementData");
        elementData.setAccessible(true);
        Object o[] = (Object[]) elementData.get(list);
        Method add = aClass.getDeclaredMethod("add", Object.class);
        add.invoke(list,50);
        System.out.println("开始集合中数据为:"+list);


    }
}
