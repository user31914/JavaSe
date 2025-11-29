package day10.HomeWork;

public class Supervisor extends Employee{
    public Supervisor(String name, String job, int salary, String cause) {
        super(name, job, salary, cause);
    }
    public void expel(Employee[] em){
       for(int i=0; i<em.length; i++){
           if(em[i] instanceof Programmer){
               System.out.println(em[i].getJob()+em[i].getName()+em[i].getCause());
           }
           else{
               System.out.println(this.getJob()+this.getName()+"开除"+em[i].getJob()+
                       em[i].getName()+"原因是："+em[i].getCause());
           }
       }
    }
}
