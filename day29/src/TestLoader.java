public class TestLoader {
    public static void main(String[] args) {
        ClassLoader classLoader = TestLoader.class.getClassLoader();
        //sun.misc.Launcher$AppClassLoader@18b4aac2
        System.out.println(classLoader);
        //sun.misc.Launcher$ExtClassLoader@4554617c
        System.out.println(classLoader.getParent());
        //null
        System.out.println(classLoader.getParent().getParent());
    }
}
