package day10.HomeWork;

public class Test {
    public static void main(String[] args) {
        Supervisor s=new Supervisor("李白","主管",0," ");
        Accounting a=new Accounting("李清照","财会",0," ");
        Programmer programmer=new Programmer("杜甫","程序员",18000,"因为代码有bug，但是人事给它一次机会");
        Artists artists =new Artists("李商隐","美工人员",7000,"因为设计不合理");
        Tester tester =new Tester("白居易","测试人员",10000,"因为bug未测试出来");
        Employee[]employees={programmer,tester,artists};
        s.expel(employees);
        a.pay(employees);

    }
}
