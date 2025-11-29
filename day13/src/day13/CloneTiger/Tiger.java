package day13.CloneTiger;

import java.util.Objects;

public class Tiger implements Cloneable {
    private int weight;
    private double height;

    public Tiger() {
    }

    public Tiger(int weight, double height) {
        this.weight = weight;
        this.height = height;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tiger tiger = (Tiger) o;
        return Double.compare(weight, tiger.weight) == 0 && Double.compare(height, tiger.height) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, height);
    }

    @Override
    public String toString() {
        return "老虎" +
                "体重为" + weight +
                "千克, 身高为" + height +
                "米";
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
