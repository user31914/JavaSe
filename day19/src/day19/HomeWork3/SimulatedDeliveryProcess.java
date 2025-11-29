package day19.HomeWork3;

import java.util.ArrayDeque;
import java.util.Deque;

public class SimulatedDeliveryProcess {
    public static void main(String[] args) {
//3、模拟电商快递业务执行流程如下
//1）货品已出库
//2）上门收取快递
//3）送到快递分包中心
//4）货物运输途中
//5）货物已由快递员送货到小区分配中心
//6）货物已被取走
        Deque<String>processQueue = new ArrayDeque<String>();
        processQueue.offer("货品已出库");
        processQueue.offer("上门收取快递");
        processQueue.offer("送到快递分包中心");
        processQueue.offer("货物运输途中");
        processQueue.offer("货物已由快递员送货到小区分配中心");
        processQueue.offer("货物已被取走");
        Deque<String>deliveryProcess=new ArrayDeque<>();
        inQueue(deliveryProcess,outQueue(processQueue));
        System.out.println(deliveryProcess.peekLast());
        inQueue(deliveryProcess,outQueue(processQueue));
        System.out.println(deliveryProcess.peekLast());
        inQueue(deliveryProcess,outQueue(processQueue));
        System.out.println(deliveryProcess.peekLast());
        inQueue(deliveryProcess,outQueue(processQueue));
        System.out.println(deliveryProcess.peekLast());
        inQueue(deliveryProcess,outQueue(processQueue));
        System.out.println(deliveryProcess.peekLast());
        System.out.println("快递公司已完成的业务:"+deliveryProcess);





    }
    public static String outQueue(Deque<String> processQueue) {
      if (!processQueue.isEmpty()) {
          String outStr=processQueue.poll();
          return outStr;
      }
      else{
          throw new NullPointerException();
      }
    }
    public static void inQueue(Deque<String> processQueue,String inStr) {
        processQueue.offer(inStr);
    }
}
