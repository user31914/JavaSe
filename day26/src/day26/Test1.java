package day26;

public class Test1 {
    public static void main(String[] args) throws InterruptedException {
        Numobject num=new Numobject();
        Thread t1=new Thread(()->{
            num.add();
        });

        Thread t2=new Thread(()->{
            num.sub();
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(num.getNum());
    }

}
class Numobject{
    private static int num;
    public synchronized void add(){
        num++;
    }
    public synchronized void sub(){
        num--;
    }
    public synchronized int getNum(){
        return num;
    }

    public synchronized static void test(){}

    public static void test1(){
        synchronized (Numobject.class){//在static方法中，不能使用this

        }
    }
}
