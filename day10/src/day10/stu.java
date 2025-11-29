package day10;

public class stu {
    private stu(){}
    private static stu s=new stu();
    private static  stu get(stu s){

        return s;
    }
}
