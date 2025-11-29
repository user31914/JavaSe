package day08.HomeWork1;

public class TestPhone {
    public static void main(String[] args) {
        Phone phone1 = new Phone("黑色","Mate40","华为",200);
        Phone phone2 = new Phone("白色","v70","荣耀",189);
        phone1.call();
        phone2.sendMessage();
    }
}
