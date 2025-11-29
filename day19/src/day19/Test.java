package day19;

public class Test {
    public static void main(String[] args) {
        //用递归求1——100的和
        System.out.println(function(100));
    }
//   public static int function(int num){
//        if(num==0)
//        {
//            return 0;
//        }
//       return num+function(num-1);
//   }
    //求斐波那契数列中第n个数
    //斐波那契数列 1 1 2 3 5 8 13
    public static int function(int n) {
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        return function(n-1) + function(n-2);
    }
}
