package day04;

import java.util.Scanner;

public class Homework2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入学生的分数，分数在0~100之间：");
        int score = sc.nextInt();
        int rank=0;
        if(score>=0&&score<=59){
         rank=1;
        }
        else if(score>=60&&score<=69){
            rank=2;
        }
        else if(score>=70&&score<=79){
            rank=3;
        }
        else if(score>=80&&score<=89){
            rank=4;
        }
        else{
            rank=5;
        }
        switch(rank){
            case 1: System.out.println("学生分数等级为E");break;
            case 2: System.out.println("学生分数等级为D");break;
            case 3: System.out.println("学生分数等级为C");break;
            case 4: System.out.println("学生分数等级为B");break;
            case 5: System.out.println("学生分数等级为A");break;
        }
    }
}
