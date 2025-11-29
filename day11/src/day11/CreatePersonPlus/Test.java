package day11.CreatePersonPlus;

public class Test {
    public static void main(String[] args) {
        Creator creator=new CreateFactory();
        Person person1=creator.createPerson("阳绳");
        person1.eat();
        person1.sleep();
        person1.speak();
        Person person2=creator.createPerson("阴绳");
        person2.eat();
        person2.sleep();
        person2.speak();
    }
}
