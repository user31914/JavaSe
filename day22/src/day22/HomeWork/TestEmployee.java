package day22.HomeWork;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

public class TestEmployee {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Y1012", "李白", "男", 29, 12000, "研发部", LocalDate.of(2016, 10, 10)));
        employees.add(new Employee("C2404", "杜甫", "男", 28, 14000, "产品部", LocalDate.of(2017, 9, 5)));
        employees.add(new Employee("Y1035", "白居易", "男", 27, 11000, "研发部", LocalDate.of(2018, 5, 21)));
        employees.add(new Employee("Y1089", "李商隐", "男", 29, 15000, "研发部", LocalDate.of(2016, 3, 19)));
        employees.add(new Employee("C2675", "李清照", "女", 24, 8000, "产品部", LocalDate.of(2021, 7, 16)));
        employees.add(new Employee("X3021", "陆游", "男", 32, 18000, "项目部", LocalDate.of(2014, 12, 20)));
        //employees.forEach(System.out::println);

        //1.按照上述数据，公司设立了哪些部门
       // System.out.println("1.公司成立了以下部门:");
       // printDepartment(employees);

        //2.获取入职日期最早的员工信息
        //System.out.println("2.入职日期最早的员工信息为:");
        //getFirstEmployee(employees);

        //3.计算研发部门的总工资数和平均工资数
        //System.out.println("3.研发部门的总工资数和平均工资数是:");
        //getDepartmentSalary(employees, "研发部");

        //4.获取所有姓李的员工，计算人数
        //getSurname(employees, "李");

        //5.将所有员工按年龄进行升序排列，年龄相同，按工资升序排列
//        System.out.println("5.将所有员工按年龄进行升序排序,年龄相同，按工资升序排序:");
//        sortEmployees(employees);

        //6.将所有员工按入职日期降序排列
        System.out.println("6.所有员工按入职日期降序排序:");
        sortDateEmployees(employees);

        //7.将员工按姓名长度进行分组，2个字符的一组，3个字符的一组
        System.out.println("7.将员工按姓名长度进行分组，2个字符的一组，3个字符的一组");
        groupEmployee(employees);

        //8.将所有产品部门工资不足10000的员工，加薪1000元
        addSalary(employees, "产品部", 10000, 1000);

        //9.返回所有员工的编号，按字母顺序升序排列
        System.out.println("9.返回所有员工编号,按字母顺序升序排序:");
        for (String string : getID(employees)) {
            System.out.print(string + " ");
        }
        System.out.println();
        //10.获取所有员工姓名，得到一个字符串数组
        System.out.println("10.获取所有员工姓名，得到一个字符串数组:");
        String[] names = getNames(employees);
        for (String name : names) {
            System.out.print(name + " ");
        }
    }

    public static String[] getNames(List<Employee> employees) {
        String[] collect = employees.stream().map(Employee::getName).toArray(String[]::new);
        return collect;
    }

    public static List<String> getID(List<Employee> employees) {
        List<String> collect = employees.stream().map(Employee::getId).sorted().collect(Collectors.toList());
        return collect;
    }

    public static void addSalary(List<Employee> employees, String department, int salary, int adSalary) {
        System.out.println("8.将所有" + department + "工资不足" + salary + "的员工,加薪" + adSalary + "元:");
        System.out.println("加薪前," + department + "员工信息:");
        for (Employee employee : employees) {
            if (employee.getDepartment().equals(department)) {
                System.out.println(employee);
            }
        }
        System.out.println("加薪后," + department + "员工信息:");
        employees.stream().filter(x -> x.getDepartment().equals(department)).map(x -> {
            Employee employee = new Employee();
            employee = x;
            if (employee.getSalary() < salary) {
                employee.setSalary(employee.getSalary() + adSalary);
                return employee;
            }
            return employee;
        }).forEach(System.out::println);
    }

    public static void groupEmployee(List<Employee> employees) {
        Map<String, List<Employee>> collect = employees.stream().collect(Collectors.groupingBy(e -> {
            if (e.getName().length() == 2) {
                return "两个字的名字";
            } else if (e.getName().length() == 3) {
                return "三个字的名字";
            }
            return "四个字的名字";
        }));
        collect.forEach((k, v) -> {
            System.out.println(k + ":");
            v.forEach(System.out::println);
        });
    }

    public static void sortDateEmployees(List<Employee> employees) {
//        employees.stream().sorted((o1, o2) -> {
//            int a=(int)o1.getStartDate().until(LocalDate.now(),ChronoUnit.DAYS);
//            int b=(int)o2.getStartDate().until(LocalDate.now(),ChronoUnit.DAYS);
//            return b-a;
//        });
        employees.stream().sorted(Comparator.comparing(Employee::getStartDate).reversed())
                .forEach(System.out::println);
    }

    public static void sortEmployees(List<Employee> employees) {
        employees.stream().sorted(Comparator.comparingInt(Employee::getAge)
                .thenComparing(Employee::getSalary)).forEach(System.out::println);
    }

    public static void getSurname(List<Employee> employees, String surname) {
        long count = employees.stream().filter(em -> em.getName().startsWith(surname))
                .count();
        System.out.println("4.姓" + surname + "员工有" + count + "人");
    }

    public static void getDepartmentSalary(List<Employee> employees, String department) {
        IntSummaryStatistics iss = employees.stream().filter(e -> e.getDepartment().equals(department))
                .mapToInt(Employee::getSalary).summaryStatistics();
        System.out.println(department + "的总工资数是:" + iss.getSum());
        System.out.println(department + "的平均工资数是:" + iss.getAverage());
    }

    public static void getFirstEmployee(List<Employee> employees) {
        System.out.println(employees.stream().max((o1, o2) -> {
            int a = (int) o1.getStartDate().until(LocalDate.now(), ChronoUnit.DAYS);
            int b = (int) o2.getStartDate().until(LocalDate.now(), ChronoUnit.DAYS);
            return a - b;
        }).get());
    }

    public static void printDepartment(List<Employee> employees) {
        //map将筛选出部门，用set集合进行重
        Set<String> collect = employees.stream().map(Employee::getDepartment).collect(Collectors.toSet());
        collect.forEach(System.out::println);

    }
}
