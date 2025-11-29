package day14;

import java.util.Scanner;
public class CheckIDCard {
    public static void main(String[] args) {
        //1、从键盘接收用户身份证号码，必须是18位长，前17位必须是数字，最后1位必须是数字或大写X（使用普通方法和
       // 正则表达式，分别验证），如果身份证号码正确，则只显示前6位和后4位，中间8位生日部分以*号替换.
       // 根据倒数第2位，判断性别，单数显示“先生”，双数显示“女士”。
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入身份证，长18位，前17位数字，最后一位数字或者大写X");
        while(true){
            String IdCard = sc.next();
            int len = IdCard.length();
            if(IdCard.length() != 18){
                System.out.println("输入的身份证长度不对,重新输入");
                continue;
            }
            String str=IdCard.substring(0,len-1);//获取前17位
            char[]ch=str.toCharArray();
            boolean flag=false;
            for(int i=0;i<ch.length;i++){
                if(!(ch[i]>='0'&&ch[i]<='9')){
                    flag=true;
                    break;
                }
            }
            if(flag){
                System.out.println("前17位不是全部数字，重新输入：");
                continue;
            }
            boolean last=false;
            if(IdCard.endsWith("X")||(IdCard.charAt(IdCard.length()-1)>='0'&&IdCard.charAt(IdCard.length()-1)<='9')){
                last=true;
            }
            if(!last){
                System.out.println("最后一位不是大写X或者0-9的数字，重新输入");
                continue;
            }
            StringBuffer sb=new StringBuffer(IdCard);
            sb.replace(6,14,"********");
            int number=IdCard.charAt(IdCard.length()-2);
            if(number%2==0){
                System.out.println("这位女士输入的身份证是："+sb.toString());
                break;
            }
             else{
                System.out.println("这位先生输入的身份证是："+sb.toString());
                break;
            }

        }

    }
}