package day14;
import java.util.Scanner;
public class ChatFilter {
    public static void main(String[] args) {
        //2、实现聊天过滤器，完成功能如下：用户从键盘录入聊天内容，系统会对聊天内容进行过滤，
        // 如果出现了限定文字，对其进行替换成*号处理(几个字替换成几个*号)。
        Scanner sc = new Scanner(System.in);
        String[]banMessages={"傻蛋","TMD","小日本"};
        while(true){
            System.out.println("请输入聊天的内容:");
            String input = sc.nextLine();
            if("退出聊天".equals(input)){
                break;
            }
            input.replaceAll(" ","");
            for(String message:banMessages){
                if(input.contains(message)){
                    input=input.replace(message,getStar(message));
                }
            }
            System.out.println(input);
        }
    }
   public static String getStar(String message){
        String sum=" ";
        for(int i=0;i<message.length();i++){
            sum+="*";
        }
        return sum;
   }
}
