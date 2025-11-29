package day11.Library;

public class Administrator {
    private String name;
    public static void check(String name,Student []students){
       for (int i = 0; i < students.length; i++) {
           if("红色".equals(students[i].getLc().getColor())&&"A类".equals(students[i].getLc().getGrade())){
               System.out.println("管理员"+name+"检查学生"+students[i].getName()+"是"+students[i].getLc().getColor()+students[i].getLc().getGrade()+"借书证，可以借到《java基础》");
           }
           else if("红色".equals(students[i].getLc().getColor())&&"B类".equals(students[i].getLc().getGrade())){
               System.out.println("管理员"+name+"检查学生"+students[i].getName()+"是"+students[i].getLc().getColor()+students[i].getLc().getGrade()+"借书证，可以借到《mysql数据库》");
           }
           else{
               System.out.println("管理员"+name+"检查学生"+students[i].getName()+"是"+students[i].getLc().getColor()+students[i].getLc().getGrade()+"借书证，可以借到《java编程思想》");
           }
       }
    }

    public Administrator() {
    }

    public Administrator(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
