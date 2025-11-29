package day12;

public class test1 {
    public static void main(String[] args) {
        outerAnnoy.test(new addInterface() {
            @Override
            public void add(int a, int b) {
                System.out.println(a+b);
            }
        },10,20);
    }
}
class outerAnnoy{
    public static void test(addInterface ai ,int x,int y){
        ai.add(x,y);
    }
}

interface  addInterface{
    void add(int a, int b);
}


//class addImpl implements addInterface{
//
//    @Override
//    public void add(int a, int b) {
//        System.out.println(a+b);
//    }
//}