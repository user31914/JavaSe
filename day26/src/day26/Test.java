package day26;

public class Test {
    static int x=0;
    public static void main(String[] args) throws InterruptedException {
Thread t1=new Thread(()->{
    for (int i = 0; i < 10000; i++) {
        synchronized (Test.class) {
            x++;
        }

    }
});
        Thread t2=new Thread(()->{
            for (int i = 0; i < 10000; i++) {
                synchronized (Test.class) {
                    x--;
                }
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(x);
    }
}
