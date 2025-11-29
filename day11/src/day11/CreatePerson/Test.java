package day11.CreatePerson;

public class Test {
    public static void main(String[] args) {
        Person person1 =Creator.createPerson("男人");
        person1.eat();
        person1.sleep();
        person1.speak();
        Person person2 =Creator.createPerson("女人");
        person2.eat();
        person2.sleep();
        person2.speak();
    }
}
