package day25.HomeWork;

import java.text.DecimalFormat;
import java.util.concurrent.TimeUnit;

public class TurtleAndRabbitRace {
    public static void main(String[] args) {
        //2、使用多线程模拟龟兔赛跑场景，一共要跑100米，
        // 乌龟每次跑1到3米，兔子每次跑3到5米，兔子跑超过70米后，中间休息2毫秒，看最后比赛结果
     Thread turtle=turtleRun();
     Thread rabbit=rabbitRun();
     turtle.start();
     rabbit.start();

    }
    public static Thread turtleRun(){
        Thread turtle=new Thread(()->{
            DecimalFormat df=new DecimalFormat("##.##");//格式化十进制数字
            double t;
            double len = 0;
            while (true){
                t=Math.random()*2+1;
                len+=t;
                System.out.println("\t\t乌龟跑了"+df.format(len)+"米");
                if(len>=100){
                    System.out.println("\t\t乌龟到达终点");
                    break;
                }
            }
        });
        return turtle;
    }
    public static Thread rabbitRun(){
        Thread rabbit=new Thread(()->{
            DecimalFormat df=new DecimalFormat("##.##");//格式化数字
            double t;
            double len = 0;
            boolean flag=false;
            while (true){
                t=Math.random()*2+3;
                len+=t;
                System.out.println("兔子跑了"+df.format(len)+"米");
                if(len>=70&&!flag){
                    flag=true;
                    try {
                        System.out.println("兔子休息了一会");
                        TimeUnit.MILLISECONDS.sleep(2);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                if(len>=100){
                    System.out.println("兔子到达终点");
                    break;
                }
            }
        });
        return rabbit;
    }
}
