package day12;

public class Test {
    public static void main(String[] args) {

    }
}
class OuterLocal{
    private int x;
    private static int y;
    private void test1(){}
    public void test(){
         class inner{
            public void print(){
                System.out.println(x);
                System.out.println(y);
                test1();
            }
        }
    }
}


