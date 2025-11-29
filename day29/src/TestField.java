import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class TestField {
    public static void main(String[] args) throws NoSuchFieldException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        Class clazz=Student.class;
        //获取public修饰的属性
        //如果父类有公有的属性，可以读取
//        Field[] fields = clazz.getFields();
//        for(Field f:fields){
//            System.out.println(f.getName());
//        }

        //获取所有private protected default public修饰的属性
        //不读取父类的属性，无论用什么修饰符修饰的属性
//        Field[] fields=clazz.getDeclaredFields();
//        for (Field f:fields){
//            System.out.println(f.getName());
//        }

        //获取访问修饰符
        //Field[] fields=clazz.getDeclaredFields();

        //获取单个属性的修饰符
        Field name=clazz.getDeclaredField("name");
        System.out.println(name.getName()+"\t"+name.getType().getSimpleName());
        //通过反射机制给对象的属性赋值
        Constructor constructor = clazz.getDeclaredConstructor();
        Object o = constructor.newInstance();
        name.set(o,"李白");
        Object value = name.get(o);
        System.out.println(value);


//        for(Field f:fields){
//            System.out.print(f.getModifiers());
//            Class<?> type = f.getType();//获取属性类型
//            String simpleName = type.getSimpleName();//获取标准的属性类型名字
//            System.out.print("\t"+simpleName);
//            System.out.println("\t"+f.getName());
//        }
    }
}
