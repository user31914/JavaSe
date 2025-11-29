package day08.HomeWork1;

public class Phone {
    private String color;
    private String brand;
    private String factory;
    private int weight;

    public Phone() {
    }

    public Phone(String color, String brand, String factory, int weight) {
        this.color = color;
        this.brand = brand;
        this.factory = factory;
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getFactory() {
        return factory;
    }

    public void setFactory(String factory) {
        this.factory = factory;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
    public void call(){
        System.out.println(weight+"克的"+color+factory+brand+"在打电话");
    }
    public void sendMessage(){
        System.out.println(weight+"克的"+color+factory+brand+"在发短信");
    }

}
