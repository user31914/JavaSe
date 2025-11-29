package day20;

public class Test {
    public static void main(String[] args) {
        //无参无返回值
        MyInterface myInterface=()->System.out.println("无参，无返回值");

        //有参无返回值
          MyInterface1 myInterface1=( x) -> System.out.println("x"+x);
          //有参有返回值(return和大括号一起省略)
        MyInterface2 myInterface2=( a)-> Math.abs(a);

        //有多个参数和有返回值
        MyInterface3 myInterface3=(int a, int b)-> {
                int num=1;
                for(int i=1;i<=b;i++){
                    num*=a;
                }
                return num;
            };



    }
}
interface  MyInterface{
    void show();
}
interface  MyInterface1<E>{
    void print(E e);
}
interface  MyInterface2{
    int abs(int a);
}
interface  MyInterface3{
    int  pow(int a,int b);
}