package day26.HomeWork;

import java.util.LinkedList;
import java.util.Random;
import java.util.concurrent.TimeUnit;

public class MessageQueue {
    static final Object lock = new Object();
    public static void main(String[] args) {
        MessageList ml=new MessageList(2);
        for (int i = 1; i <= 3; i++) {
          new Thread(()->{
              synchronized (lock) {
                  while(ml.getList().size()==ml.getCapacity()){
                      System.out.println("消息队列满了,无法继续写入消息"+getName()+"继续等待");
                      try {
                          lock.wait();
                      } catch (InterruptedException e) {
                          throw new RuntimeException(e);
                      }
                  }
                  String s=UtilGetID.getID();
                  Message m=new Message(s,"消息内容是"+s);
                  ml.add(m);
                  System.out.println(getName()+"写入了一条消息:"+m);
                  lock.notifyAll();
              }
          },"作家"+i+"号").start();
        }
        new Thread(()->{
            while(true){
                synchronized (lock) {
                    while(ml.getList().size()==0){
                        System.out.println("消息队列中没有消息"+getName()+"继续等待");
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    try {
                        TimeUnit.SECONDS.sleep(1);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(getName()+"获得了一条消息:"+ml.get());
                    lock.notifyAll();
                }
            }
            },"读者").start();


    }
    public static String getName(){
        return Thread.currentThread().getName();
    }
}
class MessageList{
    private int capacity;
    private LinkedList<Message> list;
    public MessageList(int capacity) {
        this.capacity = capacity;
        list = new LinkedList<>();
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public LinkedList<Message> getList() {
        return list;
    }

    public void setList(LinkedList<Message> list) {
        this.list = list;
    }

    public void add(Message m) {
     list.addLast(m);
    }
    public Message get() {
        return list.removeFirst();
    }
}
class Message{
    private String id;
    private String message;
    public Message(String id, String message) {
        this.id = id;
        this.message = message;
    }

    @Override
    public String toString() {
        return "Message{" +
                "id='" + id + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
class UtilGetID{
    public static String getID(){
        StringBuffer sb=new StringBuffer();
        sb.append("qq");
        for(int i=0;i<5;i++){
            sb.append(new Random().nextInt(10));
        }
        return sb.toString();
    }
}