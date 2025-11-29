package com.coder.HomeWork2;

import java.lang.reflect.Proxy;

public class Test {
    public static void main(String[] args) throws NoSuchFieldException {
//        FinancialManagementModule fmm=new FinancialManagementModuleImpl();
//        FinancialManagementModule fmm1 = (FinancialManagementModule) Proxy.newProxyInstance(fmm.getClass().getClassLoader(), fmm.getClass().getInterfaces(), new Handler(fmm));
//        fmm1.FinancialManagement();

        UserManagementModule umm=new UserManagementImpl();
        UserManagementModule umm1=(UserManagementModule) Proxy.newProxyInstance(umm.getClass().getClassLoader(), umm.getClass().getInterfaces(), new Handler(umm));
        umm1.UserManagement();
    }
}
