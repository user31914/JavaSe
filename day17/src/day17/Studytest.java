package day17;

import java.util.ArrayList;
import java.util.Random;

public class Studytest {
    public static void main(String[] args) {
        //1、随机生成1000个电话号码，存入集合中，要求电话号码必须是1开头，
        //第2位必须是[3\5\7\8\9]中的一位，后面是9位数字
        //2、从1000个电话号码中随机抽取4个做为中奖号码
        //3、中奖号码只显示前3位和后4位，中间4位用*号代替
        Random rand = new Random();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            StringBuffer stringbuffer = new StringBuffer();
            while(true){
                for(int j = 0; j < 11; j++){
                    stringbuffer.append(rand.nextInt(10));
                }
                String regex="1[35789]\\d{9}]";
                String number = stringbuffer.toString();
                if(number.matches(regex)){
                    list.add(number);
                    break;
                }
                else{
                    stringbuffer=new StringBuffer();
                }
            }
        }
        for (String str : list) {
            System.out.println(str+"\t");
        }
    }
}
