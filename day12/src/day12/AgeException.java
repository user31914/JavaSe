package day12;

public class AgeException extends Exception{
    public AgeException(){
        super("年龄不符合条件");
    }
    public AgeException(String message){
        super(message);
    }
}
