package day24.HomeWork3;

import day24.HomeWork1and2.User;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;
import java.util.Scanner;

public class TestLoginSystem {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        //users文件中存有以下账号供于测试：
        //huanghua 123456
        //zhangsan 123
        //lisi 1234
       File file=new File("D:/users");
       String loginName = login(file);
        createLog(loginName);

    }
    public static String login(File file) throws IOException, ClassNotFoundException {
     Scanner scanner=new Scanner(System.in);
        System.out.println("请输入用户名:");
        String name=scanner.next();
        System.out.println("请输入用户密码:");
        String password=scanner.next();
        boolean exist = isExist(file, name);
        if(!exist){
            System.out.println("用户名不存在");
            return null;
        }
        boolean b=isTrue(file,name,password);
       if(b){
           System.out.println("登录成功，开始序列化");
           serializable();
           return name;
       }
       else{
           System.out.println("用户密码错误");
           return null;
       }
    }
    public static void serializable() throws IOException {
        ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("D:/student"));
        Student student = (Student)getPropertiesIfo("student");
        oos.writeObject(student);
        oos.close();
        DataOutputStream dos=new DataOutputStream(new FileOutputStream("D:/teacher"));
        Teacher teacher = (Teacher) getPropertiesIfo("teacher");
        dos.writeUTF(teacher.getName());
        dos.writeInt(teacher.getAge());
        dos.close();
    }
    public static Object getPropertiesIfo(String person){
        ResourceBundle rb=ResourceBundle.getBundle("day24/HomeWork3/use");
          Student s= new Student(rb.getString("studentName"),rb.getString("studentGender"),
                Integer.parseInt(rb.getString("studentAge")));
        //System.out.println(s);
        Teacher t= new Teacher(rb.getString("teacherName"),rb.getString("teacherGender"),
                Integer.parseInt(rb.getString("teacherAge")));
        //System.out.println(t);
       if(person.equals("student")){
           return  s;
       }
        if(person.equals("teacher")){
            return  t;
        }
        return null;
    }
    public static boolean isExist(File file, String name){
        File[] files = file.listFiles();
        for (File file1 : files) {
            if(file1.getName().equals(name)){
                return true;
            }
        }
        return false;
    }
    public static boolean isTrue(File file,String username,String password) throws IOException, ClassNotFoundException {
        String userPassword = deserialize(file, username);
        return password.equals(userPassword);
    }
    public static String deserialize(File file,String name) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream(new File(file,name));
        ObjectInputStream ois=new ObjectInputStream(fis);
        User u= (User)ois.readObject();
        ois.close();
        return u.getPassword();

    }
    public static void createLog(String name) throws IOException {
        File file=new File("D:/user.log");
        FileOutputStream fos=new FileOutputStream(file);
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(fos));
        File file1=new File("D:/student");
        File file2=new File("D:/teacher");
        bw.write("操作人:"+name);
        bw.newLine();
        bw.write("操作时间:"+ DateTimeFormatter.ofPattern("yyyy年MM月dd日").format(LocalDate.now()));
        bw.newLine();
        bw.write("操作文件大小分别为:"+ file1.length()+"字节和"+file2.length()+"字节");
        bw.close();
    }
    //测试反序列化
//    public static void reSerialize() throws IOException, ClassNotFoundException {
//        ObjectInputStream ois=new ObjectInputStream(new FileInputStream("D:/student"));
//        Student student = (Student) ois.readObject();
//        System.out.println(student);
//    }
}
