package day27;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.*;

public class TestFixedThreadPool {
    public static void main(String[] args) {
       //fix2();
       // cached1();
        //testTimer();
       //schedule();
        testSchedule();
    }
    public static void testSchedule(){
        ScheduledExecutorService executorService = Executors.newScheduledThreadPool(2);
        //反复执行
        executorService.scheduleAtFixedRate(()->{
            System.out.println("任务执行");
        },1,1,TimeUnit.SECONDS);
    }
    public static void schedule(){
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);
        scheduledExecutorService.schedule(()->{
            try {
                TimeUnit.SECONDS.sleep(1);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("任务1");
        },1,TimeUnit.SECONDS);
        scheduledExecutorService.schedule(()->{
            System.out.println("任务2");
        },1,TimeUnit.SECONDS);
        scheduledExecutorService.shutdown();
    }
    public static void testTimer(){
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                System.out.println("任务1");
                try {
                    TimeUnit.SECONDS.sleep(1);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        ,1000);
        timer.schedule(new TimerTask() {
                           public void run() {
                               System.out.println("任务2");
                           }
                       }
                ,1000);
    }
    public static void cached1(){
        ExecutorService pool = Executors.newCachedThreadPool();
        for (int i = 0; i < 20; i++) {
            pool.execute(() ->
            {
                try {
                    TimeUnit.MILLISECONDS.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName()+":正在执行");
            });
        }
        pool.shutdown();
    }

    public static void cached() {
        SynchronousQueue<Integer>queue = new SynchronousQueue<>();
        new Thread(()->{
            for (int i = 1; i <=10; i++) {
                System.out.println("生产一个产品\t"+i);
                try {
                    queue.put(i);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
        new Thread(()->{
            for (int i = 1; i <=10; i++) {
                System.out.println("消费一个产品\t"+i);
                try {
                    queue.take();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    public static void single() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
    }

    public static void fix() {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        for (int i = 0; i < 20; i++) {
            executorService.execute(() -> {
                try {
                    TimeUnit.MILLISECONDS.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + "正在执行任务");
            });
        }
    }

    public static void fix2() {
        ExecutorService executorService = Executors.newFixedThreadPool(1);
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        threadPoolExecutor.setMaximumPoolSize(3);
        threadPoolExecutor.setCorePoolSize(3);
        for (int i = 0; i < 20; i++) {
            threadPoolExecutor.execute(() -> {
                try {
                    TimeUnit.MILLISECONDS.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.println(Thread.currentThread().getName() + "正在执行任务");
            });
        }
        threadPoolExecutor.shutdown();
    }
}
