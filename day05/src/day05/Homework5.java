package day05;

public class Homework5 {
    public static void main(String[] args) {
        //5、输出100以内的所有完数(所有的真因子和正好等于它本身，例如6=1+2+3)
        //   28=1+2+4+7+14
        int sum=0;
        System.out.print("100以内所有的完数：");//完数不是素数,出本身外还要有因子
        for (int i = 2; i <= 100; i++) {
            out:for(int j = 2; j<= Math.sqrt(i); j++){
                for (int k = i; k >= Math.sqrt(i); k--){
                    if(j*k == i){
                     sum+=j;
                     sum+=k;
                     continue out;
                    }
                }
            }
            if(sum +1== i){
                System.out.print(i+" ");
                sum=0;
            }
            else{
                sum=0;
            }
        }
    }
}
