package day27;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class Test5 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService = Executors.newFixedThreadPool(3);
        //testSubmit(executorService);
        //testInvokeAll(executorService);
        invokeAny(executorService);
    }

    public static void invokeAny(ExecutorService es) throws ExecutionException, InterruptedException {
        Integer a = es.invokeAny(Arrays.asList(
                () -> {
                    System.out.println("执行任务1");
                    TimeUnit.MILLISECONDS.sleep(300);
                    return 10;
                },
                () -> {
                    System.out.println("执行任务2");
                    TimeUnit.MILLISECONDS.sleep(600);
                    return 30;
                },
                () -> {
                    System.out.println("执行任务3");
                    TimeUnit.MILLISECONDS.sleep(800);
                    return 60;
                }));
        System.out.println(a);
        es.shutdown();

    }

    public static void testInvokeAll(ExecutorService es) throws InterruptedException {
        List<Callable<String>> list = Arrays.asList(
                () -> {
                    System.out.println("任务1");
                    return "执行任务1";
                }, () -> {
                    System.out.println("任务2");
                    return "执行任务2";
                }, () -> {
                    System.out.println("任务3");
                    return "执行任务3";
                });
        List<Future<String>> futures = es.invokeAll(list);
        futures.forEach(fu -> {
            try {
                System.out.println(fu.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });
        es.shutdown();

    }

    public static void testSubmit(ExecutorService es) throws ExecutionException, InterruptedException {
        Future<Integer> submit = es.submit(new Callable<Integer>() {
            public Integer call() throws Exception {
                int sum = 0;
                for (int i = 0; i <= 100; i++) {
                    sum += i;
                }
                return sum;
            }
        });
        es.shutdown();
        System.out.println(submit.get());
    }
}
