package day08.HomeWork2;

public class Management {
    public boolean checkStuAge(Student s){
        int age=s.getAge();
        if(age<18){
            return false;
        }
        return true;
    }
}
