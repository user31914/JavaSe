package day12.Homework2;
import java.util.Scanner;
public class RegistrationIDSystem {
    public static void main(String[] args)  {
   final String[]messages={"123456789123456789","789456123123456789","778899445566112233"};
   Scanner sc=new Scanner(System.in);
        System.out.println("欢迎来到酒店身份登记系统，请输入您的身份证:");
        String ID=sc.next();
        for(String str:messages){
            if(str.equals(ID)){
                try {
                    throw new IDException("身份证"+ID+"异常，与公安网在逃人员信息相同，可能是逃犯");
                } catch (IDException e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
        System.out.println("成功登记信息入住！");
    }
}
