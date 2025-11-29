package day09;

public class Single2 {
    //懒汉式单例模式
    private Single2() {
    }

    private static Single2 single2;

    public static Single2 getInstance() {
        if (single2 == null) {
            single2 = new Single2();
            return single2;
        }
        return single2;
    }
}
