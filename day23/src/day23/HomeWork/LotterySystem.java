package day23.HomeWork;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class LotterySystem {
    public static void main(String[] args) throws IOException {
        //3、完成福利彩票系统：要求，用户从键盘录入彩票类型（3D或5D彩票）和注数。
        // 将当前系统时间、彩票流水号（10位随机数）、及生成的彩票号码，写入文本文件中
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("请输入购买彩票的类型:");
        String type = sc.next();
        System.out.println("请输入注数:");
        int count = sc.nextInt();
        List<List<Integer>> lotteryList = new ArrayList<>();
        File file =new File("D:/aaa/彩票订单.txt");
        write(file,"当前系统时间:"+getSystemTime());
        write(file,"彩票流水号:"+getOrderNum());
        write(file,type+"彩票号码:");
        getLotteryNum(lotteryList,type,count);
        for (int i = 0; i < lotteryList.size(); i++) {
            write(file,"第"+i+"注:"+lotteryList.get(i).toString());
        }

    }
        public static void write(File file,String information ) throws IOException {
            FileWriter fw = new FileWriter(file,true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(information);
            bw.newLine();
            bw.close();
        }
        public static String getOrderNum(){
        Random rand = new Random();
        StringBuffer sb = new StringBuffer();
        for(int i=0;i<10;i++){
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
        }
        public static String getSystemTime(){
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter dtf=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            return dtf.format(now);
        }
        public static void getLotteryNum(List<List<Integer>> lotteryList,String type,int count) {
            Random rand = new Random();
            for (int i = 0; i < count; i++) {
                List<Integer>list=new ArrayList<>();
                if(type.equals("3D")){
                    while(true){
                        int num=rand.nextInt(10);
                        if(!list.contains(num)){
                            list.add(num);
                        }
                        if(list.size()==3){
                            break;
                        }
                    }
                }
                if(type.equals("5D")){
                    while(true){
                        int num=rand.nextInt(10);
                        if(!list.contains(num)){
                            list.add(num);
                        }
                        if(list.size()==5){
                            break;
                        }
                    }
                }
                lotteryList.add(list);
            }

        }
    }
