package day12;
import java.util.Scanner;
public class Test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("键盘输入两个数字:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int []arr=new int[10];
        try{
            arr[10]=10;
            System.out.println(a/b);

        }
        catch(ArithmeticException e){
            System.out.println("出现错误："+e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("出现数组错误"+e.getMessage());
        }

        catch(Exception e){
            System.out.println("出现错误");
        }
    }
}
