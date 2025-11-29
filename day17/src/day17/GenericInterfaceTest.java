package day17;

public class GenericInterfaceTest {
    public static void main(String[] args) {
        GenericInterface <Integer>gif=new imp();
        gif.showValue(12);
        GenericInterface <String>gif1=new imp();
        gif1.showValue("String类型");
    }
}
