package day10;

public class Car {
    private String brand;
    private String color;
//    public Car() {
//        System.out.println("父类的构造方法");
//    }
    public  Car(){}
    public Car(String brand, String color) {
        System.out.println("父类的构造方式");
    }
    void speed(){
        System.out.println("Speed");
    }
    void stop(){
        System.out.println("Stop");
    }
}
