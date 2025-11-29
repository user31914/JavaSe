import java.util.ResourceBundle;

public class Test1 {
    public static void main(String[] args) {
        ResourceBundle rb = ResourceBundle.getBundle("config");
        String userName = rb.getString("userName");
        String password = rb.getString("password");
        System.out.println(userName);
        System.out.println(password);
    }
}
