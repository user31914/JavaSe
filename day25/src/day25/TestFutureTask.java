package day25;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class TestFutureTask {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        FutureTask<Integer> futureTask = new FutureTask<>(() -> {
            int sum=0;
            for(int i=1;i<=100;i++){
                sum+=i;
            }
            Thread.sleep(2000);
            return sum;
        });
        new Thread(futureTask).start();
        Thread.sleep(3000);
        futureTask.cancel(true);
        boolean cancelled = futureTask.isCancelled();
        System.out.println(cancelled);
        System.out.println(futureTask.isDone());


//         new Thread(new Runnable() {
//             public void run() {
//                 for(int i=1;i<=100;i++){
//                     System.out.print(Thread.currentThread().getName()+" "+i+" ");
//                 }
//             }
//         },"线程2").start();
        int sum= futureTask.get();
        System.out.println(sum);
    }
}
