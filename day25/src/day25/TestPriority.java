package day25;

public class TestPriority {
    public static void main(String[] args) {
        Thread t1 = new Thread(()->{
            int x=0;
            while(true){
                System.out.println(Thread.currentThread().getName()+" "+x++);
            }
        },"线程1");

        Thread t2 = new Thread(()->{
            int x=0;
            while(true){
                System.out.println("\t\t"+Thread.currentThread().getName()+" "+x++);
            }
        },"线程2");
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
    }
}
