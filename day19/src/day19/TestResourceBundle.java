package day19;

import java.util.ResourceBundle;

public class TestResourceBundle {
    public static void main(String[] args) {

        //只写文件名，不写扩展名
        ResourceBundle user = ResourceBundle.getBundle("day19/user");
        String user1 = user.getString("username");
        System.out.println(user1);
        String password = user.getString("password");
        System.out.println(password);
    }
}
