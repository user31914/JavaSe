package day11.Library;

public class Test {
    public static void main(String[] args) {
        LibraryCard card1 = new LibraryCard("红色","A类");
        LibraryCard card2 = new LibraryCard("红色","B类");
        LibraryCard card3 = new LibraryCard("绿色","C类");
        Student s1=new Student("李白",card1);
        Student s2=new Student("李白",card2);
        Student s3=new Student("李白",card3);
        Student[]students={s1,s2,s3};
        Administrator.check("杜甫",students);

    }
}
