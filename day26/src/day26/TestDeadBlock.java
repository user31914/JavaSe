package day26;

public class TestDeadBlock {
    static final Object pen=new Object();
    static final Object paper=new Object();
    public static void main(String[] args) {
              new Thread(() ->{
                  synchronized (pen){
                      System.out.println("t1线程拿到了笔");
                      synchronized (paper){
                          System.out.println("t1线程拿到了纸");
                          System.out.println("t1线程可以开始写字了");
                      }
                  }
              }).start();

        new Thread(() ->{
            synchronized (paper){
                System.out.println("t2线程拿到了纸");
                synchronized (pen){
                    System.out.println("t2线程拿到了笔");
                    System.out.println("t2线程可以开始写字了");
                }
            }
        }).start();
    }
}
