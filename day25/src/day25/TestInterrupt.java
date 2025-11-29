package day25;

public class TestInterrupt {
    public static void main(String[] args) {
//        Thread thread = new Thread(() ->{
//            System.out.println("子线程休眠");
//            SleepUtil.sleep(2);
//        });
//        thread.start();
//        SleepUtil.sleep(1);
//        thread.interrupt();
//        System.out.println(thread.isInterrupted());

        Thread thread = new Thread(()->{
            while(true){
                System.out.println("子线程循环执行");
                boolean interrupted = Thread.currentThread().isInterrupted();
                if(interrupted){
                    break;
                }
            }
        });
        thread.start();
        SleepUtil.sleep(0.5);
        thread.interrupt();
    }
}
