package day05;

public class Homework3 {
    public static void main(String[] args) {
        //使用循环解决计算鸡兔同笼问题：50个头，120只脚，问鸡和兔分别多少只
       out: for(int i=0;i<=30;i++){
            for(int j=0;j<=50-i;j++){
                if(i*4+j*2==120&&i+j==50){
                    System.out.println("鸡有"+j+"只,兔有"+i+"只");
                }
            }
        }
    }
}
