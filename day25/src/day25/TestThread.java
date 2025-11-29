package day25;

public class TestThread {
    public static void main(String[] args) {
        System.out.println("主线程开始");
        MyThread myThread = new MyThread();
        myThread.setName("线程1");
        myThread.start();
        MyThread myThread1 = new MyThread();
        myThread1.setName("线程2");
        myThread1.start();
        System.out.println("主线程结束");
    }
}
class MyThread extends Thread {
    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println(this.getName()+":"+i);
        }
    }
}
