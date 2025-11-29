package day25.HomeWork;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class CumulativeSum {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        //1、使用2个线程，计算1+2+3...+1000的和
        FutureTask<Integer> futureTask1 = new FutureTask<Integer>(() -> {
            int sum1=0;
            for (int i = 1; i <= 500; i++) {
                sum1+=i;
            }
            return sum1;
        });
        FutureTask<Integer> futureTask2 = new FutureTask<Integer>(() -> {
            int sum2=0;
            for (int i = 501; i <= 1000; i++) {
                sum2+=i;
            }
            return sum2;
        });

        Thread thread1 = new Thread(futureTask1);
        Thread thread2 = new Thread(futureTask2);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        System.out.println("计算1+2+3+...+1000的和为："+(futureTask1.get()+futureTask2.get()));
    }
}
