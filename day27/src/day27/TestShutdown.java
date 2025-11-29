package day27;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TestShutdown {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService es= Executors.newFixedThreadPool(3);
        es.execute(() ->{
            System.out.println("执行任务1");
        });
        es.execute(() ->{
            System.out.println("执行任务2"); //TimeUnit.SECONDS.sleep(1);

        });
        es.execute(() -> {
            System.out.println("执行任务3");
        });
        System.out.println("任务全部完成");
        //es.shutdown();
        boolean b = es.awaitTermination(2, TimeUnit.SECONDS);
        System.out.println(b);
        //es.shutdown();
        //es.shutdownNow();
    }
}
