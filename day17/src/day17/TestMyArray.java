package day17;

public class TestMyArray {
    public static void main(String[] args) {
        MyArray myArray = new MyArray();
        myArray.add("黄华");
        myArray.add(12);
        myArray.add("years");
        System.out.println(myArray.getSize());
//        myArray.clear();
//        System.out.println(myArray.getSize());
        myArray.addIndex(1,"不是");
        for (int i = 0; i < myArray.getSize(); i++) {
            System.out.println(myArray.getIndex(i));
        }
    }
}
