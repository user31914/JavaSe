package day18.HomeWork2;

import day17.HomeWork1.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortEmployee {
    public static void main(String[] args) {

        //将所有员工按入职时间升序排序(老员工排在前面)，如果入职时间相同，则按工资降序排序。
        //只保留前3名数据
        day17.HomeWork1.Employee e1=new day17.HomeWork1.Employee("T1032","李白","男",25, LocalDate.of(2021,12,20),
                10000,"吉林省长春市");
        day17.HomeWork1.Employee e2=new day17.HomeWork1.Employee("C1048","杜甫","女",30, LocalDate.of(2017,10,10),
                12000,"江苏省南京市");
        day17.HomeWork1.Employee e3=new day17.HomeWork1.Employee("C1052","白居易","男",28, LocalDate.of(2019,5,22),
                15000,"江苏省江苏市");
        day17.HomeWork1.Employee e4=new day17.HomeWork1.Employee("T1035","李清照","女",31, LocalDate.of(2015,4,12),
                14000,"吉林省吉林市");
        day17.HomeWork1.Employee e5=new day17.HomeWork1.Employee("C1066","陆游","男",40, LocalDate.of(2019,5,22),
                20000,"江苏省南京市");
        day17.HomeWork1.Employee e6=new day17.HomeWork1.Employee("C1088","贺知章","男",35, LocalDate.of(2012,3,30),
                16000,"上海市");
        List<Employee> emList= new ArrayList<>();
        emList.add(e1);
        emList.add(e2);
        emList.add(e3);
        emList.add(e4);
        emList.add(e5);
        emList.add(e6);

        Collections.sort(emList, (e11, e21) -> {
            int i= e11.getStartDate().compareTo(e21.getStartDate());
            if(i==0){
                i=Integer.compare(e21.getSalary(), e11.getSalary());
            }
            return i;
        });
        for(Employee e:emList){
            System.out.println(e);
        }
        System.out.println("----------------排序后前三名：");
       for(int i=0; i<3; i++){
           System.out.println(emList.get(i));
       }
    }
}
