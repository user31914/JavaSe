import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class TestConstructor {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class<?> studentClass = Student.class;

        //反射机制创建对象并调用无参构造
//        Constructor<?> constructor = studentClass.getConstructor();
//        Object o = constructor.newInstance();
//        Student student = (Student) o;
//        System.out.println(student);

        //反射机制创建对象并且调用有参构造
//        Constructor<?> studentConstructor = studentClass.getConstructor(int.class,String.class,int.class);
//        Student student=(Student)studentConstructor.newInstance(1,"李白",25);
//        System.out.println(student);

        //当构造方法私有时，不能调用该构造方法创建对象
        //Student student = new Student();

        //当构造方法私有时，也能用反射机制创建对象
        Constructor<?>constructor = studentClass.getDeclaredConstructor();
        //setAccessible(true);取消了Java语言对访问的检查
        constructor.setAccessible(true);
        Student student = (Student) constructor.newInstance();
        student.setAge(20);
        student.setId(2);
        //student.setName("杜甫");
        System.out.println(student);

        //获取构造方法的数组
        Constructor<?>[] declaredConstructors = studentClass.getDeclaredConstructors();
         for(Constructor<?> declaredConstructor : declaredConstructors){
             System.out.println(declaredConstructor.getName());
             Class<?>[] parameterTypes = declaredConstructor.getParameterTypes();
                  for(Class<?> parameterType : parameterTypes){
                      System.out.println(parameterType.getName());
                  }
         }

    }
}
