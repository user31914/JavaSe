package day26;

public class Test3 {
    public static void main(String[] args) {
        testThreadLocal();
        //testSynchronized();
    }
    public static void testNoThreadLocal(){
        NumDemo numDemo = new NumDemo();
        for (int i = 0; i < 5; i++) {
            new Thread(()-> {
                numDemo.setData(Thread.currentThread().getName()+"的数据");
                System.out.println(Thread.currentThread().getName()+"获取"+numDemo.getData());
            }).start();
        }
    }
    public static void testThreadLocal(){
        NumDemo1 numDemo1 = new NumDemo1();
        for (int i = 0; i < 5; i++) {
            new Thread(()-> {
                numDemo1.setData(Thread.currentThread().getName()+"的数据");
                System.out.println(Thread.currentThread().getName()+"获取"+numDemo1.getData());
            }).start();
        }
    }
    public static void testSynchronized(){
        NumDemo numDemo = new NumDemo();
        for (int i = 0; i < 5; i++) {
            new Thread(()-> {
               synchronized (numDemo) {
                   numDemo.setData(Thread.currentThread().getName()+"的数据");
                   System.out.println(Thread.currentThread().getName()+"获取"+numDemo.getData());
               }
            }).start();
        }
    }
}
class NumDemo{
    private String data;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}
class NumDemo1{
    ThreadLocal<String> data=new ThreadLocal<>();

    public String getData() {
        return data.get();
    }

    public void setData(String str) {
       data.set(str);
    }
}