import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestMethod {
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, InstantiationException {
        Class clazz=Student.class;
        //1获取类中的方法

        //获得本类的所有公共方法，包括父类的
        Method[] methods = clazz.getMethods();
//        for(Method m : methods) {
//            System.out.println(m.getName());
//        }
        //获得本类中所有方法，不论修饰符，不获得父类的
        methods = clazz.getDeclaredMethods();

        //2获取方法的返回值类型
//        for(Method m : methods) {
//            Class<?> returnType = m.getReturnType();
//            System.out.println(returnType.getSimpleName()+"\t"+m.getName());
//        }
        //3获取方法的参数
//        for(Method m : methods) {
//            Class<?>[] parameterTypes = m.getParameterTypes();
//            System.out.print(m.getName()+"\t");
//           for(Class<?> p : parameterTypes) {
//               System.out.println(p.getSimpleName()+"\t");
//           }
//            System.out.println();
//        }
        //4获取方法的异常列表
//        for(Method m : methods) {
//            System.out.print(m.getName()+"\t");
//            Class<?>[] exceptionTypes = m.getExceptionTypes();
//            for(Class<?> exceptionType : exceptionTypes) {
//                System.out.print(exceptionType.getSimpleName()+"\t");
//            }
//            System.out.println();
//        }
        //5获取方法的注解
//        for(Method m : methods) {
//            System.out.print(m.getName()+"\t");
//            Annotation[] annotations = m.getAnnotations();
//            for(Annotation a : annotations) {
//                System.out.print(a+"\t");
//            }
//
//            System.out.println();
//        }

        //获取一个方法并调用(有参数,有返回值)
        Method add = clazz.getMethod("add",int.class,int.class);
        Object o = clazz.getConstructor().newInstance();
        Object invoke = add.invoke(o, 10, 20);
        System.out.println(invoke);

        //获取一个方法并调用(有参数,没有返回值)
        Method keep2 = clazz.getMethod("keep2", double.class);
        keep2.invoke(o,13.135);
    }
}
