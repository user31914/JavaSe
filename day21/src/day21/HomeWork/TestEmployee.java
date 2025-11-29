package day21.HomeWork;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TestEmployee {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<Employee>();
        employees.add(new Employee("Y1012", "李白", "男", 29, 12000, "研发部", LocalDate.of(2016, 10, 10)));
        employees.add(new Employee("C2404", "杜甫", "男", 28, 14000, "产品部", LocalDate.of(2017, 9, 5)));
        employees.add(new Employee("Y1035", "白居易", "男", 27, 11000, "研发部", LocalDate.of(2018, 5, 21)));
        employees.add(new Employee("Y1089", "李商隐", "男", 29, 15000, "研发部", LocalDate.of(2016, 3, 19)));
        employees.add(new Employee("C2675", "李清照", "女", 24, 8000, "产品部", LocalDate.of(2021, 7, 16)));
        employees.add(new Employee("X3021", "陆游", "男", 32, 18000, "项目部", LocalDate.of(2014, 12, 20)));
        //2.判断产品部是否所有员工工资都超过10000元
        System.out.println("1.产品部所有员工工资大于10000:"+isExceedX(employees,10000,"产品部"));

        //3.判断研发部是否所有员工都是男性
        System.out.println("2.研发部是否所有员工是男性:"+ getGender(employees,"男","研发部"));

        //4.获取所有研发部工资超过10000元，入职5年(含)以上的员工信息
        System.out.println("3.研发部工资超过10000元，入职5年以上的员工信息如下:");
        getEmployeeInformation(employees,"研发部",10000,5);

        //5.获取不是项目部的员工数量
        System.out.println("4.不是项目部的员工数量是:"+getNoDepartmentCount(employees,"项目部")+"个");

        //6.获取入职5年以上的员工的最高工资
        System.out.println("5.入职5年以上最高的工资为:"+getMaxSalary(employees,5)+"元");

        //7.获取研发部年龄最小的员工信息
        System.out.println("6.研发部年龄最小的员工信息为:");
        getMinAge(employees,"研发部");

        //8.获取研发部门编号开头字母
        System.out.println("7.获取研发部门编号开头字母为:"+getStartID(employees,"研发部"));
    }
    public static String getStartID(List<Employee> employees,String department) {
        Optional<Employee> first = employees.stream().filter(em -> em.getDepartment().equals(department)).findFirst();
               StringBuffer sb = new StringBuffer();
        if(first.isPresent()) {
                   return sb.append(first.get().getId().charAt(0)).toString();
               }
               return null;
    }

    public static void getMinAge(List<Employee> employees,String department){
        Optional<Employee> min = employees.stream().filter(em -> em.getDepartment().equals(department))
                .min(Comparator.comparing(Employee::getAge));
        if(min.isPresent()){
            System.out.println(min.get());
        }
    }
    public static int getMaxSalary(List<Employee> employees,int year){
        Optional<Employee> max = employees.stream().filter(em -> em.getStartDate().until(LocalDate.now(), ChronoUnit.YEARS) >= 5)
                .max(Comparator.comparingInt(Employee::getSalary));
        if(max.isPresent()){
            return max.get().getSalary();
        }
        return -1;
    }
    public static int getNoDepartmentCount(List<Employee> employees,String departmentName){
        return (int)employees.stream().filter(em->!em.getDepartment().equals("项目部")).count();
    }
    public static void getEmployeeInformation(List<Employee> employees,String department,int salary,int year){
        employees.stream().filter(em->em.getDepartment().equals(department))
                .filter(em->em.getSalary()>salary)
                .filter(em->em.getStartDate().until(LocalDate.now(),ChronoUnit.YEARS)>=5)
                .forEach(System.out::println);
    }

     public static boolean getGender(List<Employee> employees,String gender,String department){
       return  employees.stream().filter(em->em.getDepartment().equals(department)).allMatch(em->em.getGender().equals(gender));
     }
    public static boolean isExceedX(List<Employee> employees, int x,String department) {
        return  employees.stream().filter(em -> em.getDepartment().equals(department)).allMatch(employee -> employee.getSalary() > x);
    }
}
