package day10.HomeWork;

public class Accounting extends Employee {
    public Accounting(String name, String job, int salary, String cause) {
        super(name, job, salary, cause);
    }
    public void pay(Employee[] em) {
        for (int i = 0; i < em.length; i++) {
            if (em[i] instanceof Tester) {
                System.out.println(this.getJob()+this.getName()+"给"+ em[i].getName() +"开工资为"+em[i].getSalary()+
                        "元，导致客户出现损失扣1000元，工资最后为"+(em[i].getSalary()-1000)+"元");
            } else {
                System.out.println(this.getJob()+this.getName()+"给"+ em[i].getName() +"开工资为"+em[i].getSalary()+"元");
            }
        }
    }
}

