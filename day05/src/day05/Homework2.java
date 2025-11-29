package day05;

public class Homework2 {
    public static void main(String[] args) {
        //2、打印1000以内的水仙花数(水仙花数是一个三位数，水仙花数=百位3次方+十位3次方+个位3次方)
        System.out.print("1000以内的水仙花数是：");
        for(int i=100;i<1000;i++){
            int g=i%10;
            int s=i/10%10;
            int b=i/100;
            if(i==(b*b*b)+(s*s*s)+(g*g*g)){
                System.out.print(i+" ");
            }
        }
    }
}
