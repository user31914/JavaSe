package day12.Homework2;

public class IDException extends Exception{
    public IDException(){
        super("身份证信息有异常");
    }
    public IDException(String message){
        super(message);
    }
}
