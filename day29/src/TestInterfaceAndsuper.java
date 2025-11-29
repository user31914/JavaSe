import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class TestInterfaceAndsuper {
    public static void main(String[] args) {
//        //获取接口(带泛型)实现类的泛型
//        Class<?> clazz = UserServiceImpl.class;
//
//        //获取接口的类型数组
//        Type[] genericInterfaces = clazz.getGenericInterfaces();
//        for (Type genericInterface : genericInterfaces) {
//            //判定是否是参数化类型
//            if (genericInterface instanceof ParameterizedType) {
//                //是的话进行强转
//                ParameterizedType parameterizedType = (ParameterizedType) genericInterface;
//                //获取参数化类型中的泛型的数组
//                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
//                for (Type actualTypeArgument : actualTypeArguments) {
//                    System.out.println(actualTypeArgument.getTypeName());
//                }
//            }
//        }
//    }
        Class <?>clazz = UserServiceImpl.class;
        //获得父类的Class类对象
        //Class superclass = clazz.getSuperclass();
        //System.out.println(superclass.getSimpleName());

        //获取父类的泛型
        Type genericSuperclass = clazz.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (Type actualTypeArgument : actualTypeArguments) {
                System.out.println(((Class)actualTypeArgument).getSimpleName());
            }
        }


    }
}
