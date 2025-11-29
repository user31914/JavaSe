package day26;

public class TestThread {
    static final Object lock = new Object();
    public static void main(String[] args) {
        new Thread(() ->{
            synchronized (lock) {
                System.out.println("线程1启动");
            }
        }).start();


            new Thread(() ->{
                synchronized (lock) {
                    System.out.println("线程2启动");
                }
            }).start();
    }
}
