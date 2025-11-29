package com.coder.HomeWork2;

import java.lang.reflect.Field;

public class FinancialManagementModuleImpl implements FinancialManagementModule {
    private @Anno("lisi") String userName;
    private @Anno("123456") String password;
    @Override
    public void FinancialManagement() throws NoSuchFieldException {
        Class<FinancialManagementModuleImpl> FinancialManagementModuleImplClass = FinancialManagementModuleImpl.class;
        Field userName1 = FinancialManagementModuleImplClass.getDeclaredField("userName");
        userName1.setAccessible(true);
        Anno annotation = userName1.getAnnotation(Anno.class);
        System.out.println(annotation.value()+"进行财务业务方法的调用");
    }
}
