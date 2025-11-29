package day25;

public class TestThreadState {
    public static void main(String[] args) throws InterruptedException {
        //NEW,创建线程，并没有调用start方法
//        Thread t1=new Thread(()-> System.out.println("创建线程"));
//        System.out.println(t1.getState());
//        //RUNNABLE:有可能得到了时间片，也有可能没有得到，也有可能是阻塞状态
//        t1.start();
//        System.out.println(t1.getState());

        //RUNNABLE
//         Thread t2=new Thread(()-> {
//             FileUtil.readFile();
//             FileUtil.readFile();
//             }
//        ,"Thread2" );
//         t2.start();
//         System.out.println(t2.getState());

        //TERMINATED结束状态
//        Thread t3 = new Thread(()-> System.out.println("线程3"));
//        t3.start();
//        Thread.sleep(20);
//        System.out.println(t3.getState());


        //TIMED_WAITING 有时效的等待状态
        Thread t4=new Thread(()->{
            synchronized (TestThreadState.class) {  try {
                Thread.sleep(50000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }}

        });
        t4.start();
        Thread.sleep(50);
        System.out.println(t4.getState());

        //WAITING
//        Thread t5=new Thread(()->{
//            try {
//                t4.join();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        });
//        t5.start();
//        Thread.sleep(50);
//        System.out.println(t5.getState());


        //BLOCKED阻塞状态 线程锁
        Thread t6=new Thread(()->{
            synchronized (TestThreadState.class) {
                try {
                    Thread.sleep(620000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t6.start();
        Thread.sleep(50);
        System.out.println(t6.getState());

        //join用法
//        System.out.println("主线程开始执行");
//        Thread t1=new Thread(()-> System.out.println("t1"));
//        Thread t2=new Thread(()-> System.out.println("t2"));
//        Thread t3=new Thread(()-> System.out.println("t3"));
//        t1.start();
//        t2.start();
//        t3.start();
//        t1.join();
//        t2.join();
//        t3.join();
//        System.out.println("主线程结束");


    }
}
