package day17.HomeWork1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;

public class TestEmployee {
    public static void main(String[] args) {
       Employee e1=new Employee("T1032","李白","男",25, LocalDate.of(2021,12,20),
               10000,"吉林省长春市");
        Employee e2=new Employee("C1048","杜甫","女",30, LocalDate.of(2017,10,10),
                12000,"江苏省南京市");
        Employee e3=new Employee("C1052","白居易","男",28, LocalDate.of(2019,5,22),
                15000,"江苏省江苏市");
        Employee e4=new Employee("T1035","李清照","女",31, LocalDate.of(2015,4,12),
                14000,"吉林省吉林市");
        Employee e5=new Employee("C1066","陆游","男",40, LocalDate.of(2009,6,15),
                20000,"江苏省南京市");
        Employee e6=new Employee("C1088","贺知章","男",35, LocalDate.of(2012,3,30),
                16000,"上海市");
        ArrayList<Employee>emList= new ArrayList<>();
        emList.add(e1);
        emList.add(e2);
        emList.add(e3);
        emList.add(e4);
        emList.add(e5);
        emList.add(e6);
        System.out.println("集合中员工的信息");
        for(Employee e:emList)
        {
            System.out.println(e);
        }
        statisticsSalary(emList);
        System.out.println("上海员工解散后员工信息:");
        emList=dismissEmployees(emList);
        for(Employee e:emList)
        {
            System.out.println(e);
        }

        System.out.println("根据入职时间调整的薪资:");
        adjustSalary(emList);
        for(Employee e:emList)
        {
            System.out.println(e.getName()+":"+e.getSalary());
       }

    }
    public static void adjustSalary(ArrayList<Employee>emList){
        LocalDate now=LocalDate.now();
        for(Employee e:emList){
            int month=(int) ChronoUnit.MONTHS.between(e.getStartDate(),now);
            if(month>=70){
                int newSalary=e.getSalary()+ e.getSalary()/10;
                e.setSalary(newSalary);
            }
        }
    }
    public static ArrayList dismissEmployees(ArrayList<Employee>emList){
        Iterator<Employee> iterator = emList.iterator();
        while(iterator.hasNext()){
            if(iterator.next().getWorkAddress().contains("上海市")){
                iterator.remove();
            }
        }
        return emList;
    }
    public static void statisticsSalary(ArrayList<Employee>emList){
        int t = 0;
        int c=0;
        int tCount=0;
        int cCount=0;
        for(Employee e:emList){
            String Department=new StringBuffer().append(e.getId().charAt(0)).toString();
            if("T".equals(Department)){
                t+=e.getSalary();
                tCount++;
            }
            if("C".equals(Department)){
                c+=e.getSalary();
                cCount++;
            }
        }
        //System.out.println(tCount+" "+cCount);
        try{
            System.out.println("测试部门的工资总额是:"+t+",平均工资是:"+t/tCount);
            System.out.println("研发部门的工资总额是:"+c+",平均工资是:"+c/cCount);
        }
        catch(ArithmeticException e){
            System.out.println("该部门没员工");
        }

    }
}
