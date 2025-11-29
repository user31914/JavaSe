package com.coder.HomeWork2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;

public class UserManagementImpl implements UserManagementModule{
    private @Anno("zhangsan") String userName;
    private @Anno("1234") String password;
    @Override
    public void UserManagement() throws NoSuchFieldException {
        Class<UserManagementImpl> userManagementClass = UserManagementImpl.class;
        Field userName1 = userManagementClass.getDeclaredField("userName");
        userName1.setAccessible(true);
        Anno annotation = userName1.getAnnotation(Anno.class);
        System.out.println(annotation.value()+"进行用户管理业务方法的调用");
    }
}
