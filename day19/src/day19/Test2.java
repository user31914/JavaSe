package day19;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {
        //从键盘上获取一个字符串，统计每个字符出现的次数
        Map<Character,Integer>hm=new HashMap<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个字符串:");
        String str=sc.next();
        for(int i=0;i<str.length();i++){
            if(hm.containsKey(str.charAt(i))){
                int val=hm.get(str.charAt(i));
                hm.put(str.charAt(i),val+1);
            }
            else{
                hm.put(str.charAt(i),1);
            }
        }
        hm.entrySet().forEach(System.out::println);
    }
}
