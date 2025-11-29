package day09;

//饿汉式单例模式
public class Single {
    private Single() {}
    private static Single single = new Single();

    public static Single getSingle() {
        return single;
    }
}
