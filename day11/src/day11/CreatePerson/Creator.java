package day11.CreatePerson;

public class Creator {
    public static Person createPerson(String gender) {
      if("男人".equals(gender)) {
          System.out.println("女娲创造了男人");
          return new Man();
      }
      else {
          System.out.println("女娲创造了女人");
          return new Women();
      }
    }
}
