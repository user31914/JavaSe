package day06;

import java.util.Scanner;

public class TwoArrayDemo_YHTriangle {
    public static void main(String[] args) {
//        使用二维数组打印杨辉三角形
//        1) 第1行有1个元素，第n行有n个元素
//        2) 每一行的第1个元素和最后一个元素都是1
//        3) 从第三行开始，对于非第一个元素和最后一个元素的值，都有如下算法
//        X[i][j]=x[i-1][j-1]+x[i-1][j];
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入“杨辉三角”的行数:");
        int l=sc.nextInt();
        int[][]arr=new int[l][l];
        for(int i=0;i<l;i++){
            for(int j=0;j<i+1;j++){
                if(j==0||i==j){
                    arr[i][j]=1;
                }
                else{
                    arr[i][j]=arr[i-1][j-1]+arr[i-1][j];
                }
            }
        }
        for(int i=0;i<l;i++){
            for(int j=0;j<l;j++){
                if(arr[i][j]==0){
                    continue;
                }
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
