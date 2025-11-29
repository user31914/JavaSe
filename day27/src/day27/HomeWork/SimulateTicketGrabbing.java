package day27.HomeWork;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class SimulateTicketGrabbing {
    static List<String>names= new ArrayList<>();
    static int num=10;
    public static void main(String[] args) throws InterruptedException {
        //4.使用线程池完成12306抢票处理。有10张北京去上海的火 车票，模拟30个人抢票，
        // 用10个线程完成处理，买票的过程如下：如果成功买到票，将票数减少，
        // 并显示旅客名+”已成功买票”，还剩xx张，如果没有买到票，则提示抢票失败
        addNames();
        ReentrantLock lock = new ReentrantLock();
        ExecutorService executorService = Executors.newFixedThreadPool(10);
        for (int i = 0; i < 30; i++) {
            executorService.execute(()->{
                  String name=getName();
                  System.out.println(name+"正在抢票");

                try {
                  lock.lock();
                    if(num==0){
                        System.out.println(name+"抢票失败");
                    }
                    else{
                        System.out.println(name+"抢到彩票，还剩"+(--num)+"张");
                    }
                }
              finally {
                  lock.unlock();
              }
            });
        }
        executorService.shutdown();
    }
    public static String getName(){
        Collections.shuffle(names);
      if(names.size()==0){
          return null;
      }
        return names.remove(0);
    }
    public static void addNames(){
        String []x={"赵","钱","孙","李","黄","张","范","田","蓝","郭"};
        String []m={"三","四","华","煜","韬","明","乐","花","凌","军"};
        Random r=new Random();
        while (true){
            String name=x[r.nextInt(x.length)]+m[r.nextInt(m.length)];
            if(!names.contains(name)){
                names.add(name);
            }
            if(names.size()==30){
                break;
            }
        }
    }
}
