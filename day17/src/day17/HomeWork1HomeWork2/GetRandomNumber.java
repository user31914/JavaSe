package day17.HomeWork1HomeWork2;

import java.util.ArrayList;
import java.util.Random;

public class GetRandomNumber {
    public static void main(String[] args) {
        //1、随机生成1000个电话号码，存入集合中，要求电话号码必须是1开头，
        //第2位必须是[3\5\7\8\9]中的一位，后面是9位数字
        //2、从1000个电话号码中随机抽取4个做为中奖号码
        //3、中奖号码只显示前3位和后4位，中间4位用*号代替
        Random rand = new Random();
        ArrayList<String> list = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            StringBuffer stringbuffer = new StringBuffer();
            stringbuffer.append(1);
            while(true){
                  int n=rand.nextInt(10);
                  if(n==3||n==5||n==7||n==8||n==9){
                      stringbuffer.append(n);
                      for (int j=0;j<9;j++){
                          stringbuffer.append(rand.nextInt(10));
                      }
                      list.add(stringbuffer.toString());
                      break;
                  }
            }
        }
        ArrayList<String> list2 = new ArrayList<>();
        while(true) {
            int index = rand.nextInt(1000);
            String lucky = list.get(index);
            if(!isExist(list2,lucky)){
              lucky= new StringBuffer().append(lucky).replace(4,8,"****").toString();
                list2.add(lucky);
            }
            if(list2.size()==4){
                break;
            }

        }
        System.out.println("中奖号码为:");
        for (String str : list2) {
            System.out.println(str+"\t");
       }



    }
    public static boolean isExist(ArrayList<String> list, String str){
        for(String s:list){
            if(str.equals(s)){
                return true;
            }
        }
        return false;
    }
}
