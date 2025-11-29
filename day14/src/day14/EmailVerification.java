package day14;
import java.util.Scanner;
public class EmailVerification {
    public static void main(String[] args) {
        //3、从键盘接收邮箱地址，多个邮箱使用分号分隔，分别对每个邮箱地址做验证，如果是正确地址，则提示该地址邮件发送成功，
        // 如果是错误地址，则提示该地址邮件发送失败，并统计一共成功发送了几封邮件，有几封邮件是发给qq邮箱的
        //邮箱有一个@,有一个.在@后面不与@相连，.不在最后
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入邮箱地址，多个地址用分号隔开：");
        String email = sc.nextLine();
        int right=0;
        int qqNum=0;
        if(email.contains(";")){
           String []emails= email.split(";");
           for (String s:emails){
               if(!isValidEmail(s)){
                   System.out.println(s+"，邮箱是错误地址，邮箱发送失败");
               }
               else {
                   System.out.println(s+"是正确邮箱，该邮箱发送成功");
                   if(s.contains("@qq.com")){
                       qqNum++;
                       right++;
                   }
                   else {
                       right++;
                   }
               }
           }
            System.out.println("一共成功发送了"+right+"封邮箱，其中QQ邮箱有"+qqNum+"封");
        }
    }
    public static boolean isValidEmail(String email) {
        int start= email.indexOf("@");
        int end= email.lastIndexOf("@");
        int point= email.indexOf(".");
        if(start==end && point>(end+1) && point!=email.length()-1){
            return true;
        }
        return false;

    }
}
