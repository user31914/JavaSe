package day23.HomeWork;

import java.io.*;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class SignSystem {
    public static void main(String[] args) throws IOException {
        //(1)用户名单生成：从键盘录入所有人员姓名，直到录入“完成”字样结束，将名单写入“签到表.txt”文件中
        //(2)用户签到表生成：从键盘录入签到人员姓名，直到录入“完成”字样结束，
        // 将名单写入“xxxx年xx月xx日_签到表.txt”文件中
        //(3)用户缺席表生成：通过程序比对上面两个文件，将没有签到的人员获取，
        // 写入“xxxx年xx月xx日_缺席表.txt”文件中

       // getTable("D:/aaa/签到表.txt");
        Date today = new Date();
        DateFormat df=new SimpleDateFormat("yyyy年MM月dd日");
        String format = df.format(today);
//        getTable("D:/aaa/"+format+"_签到表.txt");
        List<String>allTable = read(new File("D:/aaa/签到表.txt"));
        List<String>signTable = read(new File("D:/aaa/2025年09月13日_签到表.txt"));
        List<String>absent=getAbsent(allTable,signTable);
        File file =new File("D:/aaa/"+format+"_缺席表.txt");
        for(String s:absent){
            write(file,s);
        }


    }
    public static List<String> getAbsent(List<String>allTable,List<String>signTable){
        List<String> list= new ArrayList<>();
        for (int i = 0; i < allTable.size(); i++) {
            boolean b=isExist(signTable,allTable.get(i));
            if(b==false){
                list.add(allTable.get(i));
            }
        }
        return list;
    }
    public static boolean isExist(List<String>list,String s){
        for(int i=0;i<list.size();i++){
            if(list.get(i).equals(s)){
                return true;
            }
        }
        return false;
    }

    public static void getTable(String path) throws IOException {
        File file=new File(path);
        file.createNewFile();
     Scanner scanner = new Scanner(System.in);
        System.out.println("输入人员名单:");
        while(true){
            String name=scanner.next();
            if(name.equals("完成")){
                break;
            }
            else {
                write(file,name);
            }
        }
    }
    public static void write(File file,String information ) throws IOException {
        FileWriter fw = new FileWriter(file,true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(information);
        bw.newLine();
        bw.close();
    }
    public static List<String> read(File file) throws IOException {
        List<String> list = new ArrayList<>();
     FileReader fr = new FileReader(file);
     BufferedReader br = new BufferedReader(fr);
     String str;
     StringBuffer sb = new StringBuffer();
     while((str=br.readLine())!=null){
         list.add(str);
     }
     return list;
    }
}
