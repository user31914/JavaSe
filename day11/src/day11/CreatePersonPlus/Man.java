package day11.CreatePersonPlus;

public class Man implements Person {
    @Override
    public void eat() {
        System.out.println("男人可以吃饭");
    }

    @Override
    public void sleep() {
        System.out.println("男人可以睡觉");
    }

    @Override
    public void speak() {
        System.out.println("男人可以说话");
    }
}
