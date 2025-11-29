package day27;

import java.util.concurrent.locks.ReentrantLock;

public class TestFair {
    public static void main(String[] args) {

    }
}
class Fa implements Runnable {
    private int num =0;
    private ReentrantLock lock;

    public Fa(ReentrantLock lock) {
        this.lock = lock;
    }
    public void run() {
        while(num<100){
            try{
                lock.lock();
                System.out.println("执行任务"+num++);
            }
            finally{
                lock.unlock();
            }
        }
    }
}