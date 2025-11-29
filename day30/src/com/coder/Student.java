package com.coder;

/**
 * @author huanghua
 * @version 1.0
 * @since 1.8
 */
public class Student implements Person{
    /**
     * 计算学生成绩的方法
     * @param x 成绩数组
     * @return  总成绩
     * @deprecated
     */

    public int calcScore(int x[]){
        int score = 0;
        for(int i:x){
            score+=i;
        }
        return score;
    }
    public int calcScores(int...x){
        int score = 0;
        for(int i:x){
            score+=i;
        }
        return score;
    }

    @Override
    public void test() {

    }
    public static void method(){

    }
}
 interface Person{
    void test();
}