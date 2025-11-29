package com.coder.dynamicProxy;

public class UserServiceImpl implements UserService{
    @Override
    public void save() {
        System.out.println("保存数据");
    }

    @Override
    public void delete() {
        System.out.println("删除数据");
    }
}
