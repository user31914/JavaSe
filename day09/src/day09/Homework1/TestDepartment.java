package day09.Homework1;

public class TestDepartment {
    public static void main(String[] args) {
        Car car1=new Car("奥迪",3.2);
        Car car2=new Car("迈腾",2.8);
        Car car3=new Car("宝来",1.6);
        Car[]cars={car1,car2,car3};
        Department.calTax(cars);
    }
}
