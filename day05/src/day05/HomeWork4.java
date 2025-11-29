package day05;

public class HomeWork4 {
    public static void main(String[] args) {
        //4、输出100以内的所有素数
        System.out.print("100以内的素数有:");
        out:for(int i=2;i<=100;i++){
            for(int j = 2; j<= Math.sqrt(i); j++){
                for (int k = i; k >= Math.sqrt(i); k--){
                    if(j*k == i){
                       continue out;
                    }
                }
            }
            System.out.print(i+" ");
        }
    }
}
