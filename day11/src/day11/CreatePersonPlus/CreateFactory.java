package day11.CreatePersonPlus;

public class CreateFactory implements Creator{
    @Override
    public  Person createPerson(String type) {
        if("阴绳".equals(type)){
            System.out.println("女娲用阴绳造女人");
            return new Women();
        }
        else if("阳绳".equals(type)){
            System.out.println("女娲用阳绳造男人");
            return new Man();
        }
        else{
            System.out.println("输入错误");
            return null;
        }
    }
}
