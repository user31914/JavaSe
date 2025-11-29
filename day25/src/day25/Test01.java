package day25;

public class Test01 {
    public static void main(String[] args) {
        System.out.println("主线程开始");
//        RunnableImp runnable = new RunnableImp();
//        Thread thread =new Thread(runnable);
//        thread.start();
        new Thread(()-> {
                while(true){
                    System.out.println("Hello World");
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        }).start();
        System.out.println("主线程结束");
 }
}
class RunnableImp implements Runnable{

    @Override
    public void run() {
        while(true){
            System.out.println("Hello World");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
