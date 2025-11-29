package day17;

public class GenericClassTest {
    public static void main(String[] args) {
        GenericClass<Integer> g1=new GenericClass<>(10);
        System.out.println(g1.getValue());

        GenericClass<String> g2=new GenericClass<>("这是字符串类型");
        System.out.println(g2.getValue());
    }
}
