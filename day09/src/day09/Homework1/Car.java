package day09.Homework1;

public class Car {
    private String brand;
    private double litre;

    public Car() {
    }

    public Car(String brand, double litre) {
        this.brand = brand;
        this.litre = litre;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getLitre() {
        return litre;
    }

    public void setLitre(double litre) {
        this.litre = litre;
    }
}
