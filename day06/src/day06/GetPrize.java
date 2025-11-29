package day06;

import java.util.Random;

public class GetPrize {
    public static void main(String[] args) {
        //根据双色球摇奖规则，产生6个红球1个蓝球；
        // 红球范围1-33，蓝球范围1-16.红球不能有重复的产生。
        Random r=new Random();
        int []redArr=new int[6];
        for(int i=0;i<redArr.length;i++){
            int ballNum=r.nextInt(33)+1;
            if(!isRepeat(ballNum,redArr)){
                while (true){
                    ballNum=r.nextInt(33)+1;
                    if(isRepeat(ballNum,redArr)){
                       break;
                    }
                }
            }
            else{
                redArr[i]=ballNum;
            }

            }
            int blueNum=r.nextInt(16)+1;
        System.out.print("产生的6个红球是：");
        for(int i=0;i<redArr.length;i++){
            System.out.print(redArr[i]+" ");
        }
        System.out.println();
        System.out.println("产生的1个蓝球数字是："+blueNum);
        }

    public static boolean isRepeat(int num,int []arr ){
    for(int i=0;i<arr.length;i++){
        if(arr[i]==num){
            return false;
        }
    }
    return true;
    }
}
