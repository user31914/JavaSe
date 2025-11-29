package day11.CreatePersonPlus;

public class Women implements Person{
    @Override
    public void eat() {
        System.out.println("女人可以吃饭");
    }

    @Override
    public void sleep() {
        System.out.println("女人可以睡觉");
    }

    @Override
    public void speak() {
        System.out.println("女人可以说话");
    }
}
