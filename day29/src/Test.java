public class Test {
    public static void main(String[] args) throws ClassNotFoundException {
        //方式一：
        Class<?> clazz = Class.forName("Student");

        //方式二：
        Class <?>clazz1=Student.class;

        //方式三：
        //Student student=new Student();
//        Class <?>clazz2=student.getClass();
//        System.out.println(clazz==clazz1);
//        System.out.println(clazz==clazz2);


        //方式四：使用类加载器
        ClassLoader classLoader = Student.class.getClassLoader();
        Class<?>clazz4=classLoader.loadClass("Student");

    }
}
