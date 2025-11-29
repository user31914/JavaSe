import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class GenericDemo {
    public static void main(String[] args) throws NoSuchFieldException, NoSuchMethodException {
        //1.获取成员变量的泛型
//        Class<Demo> demoClass = Demo.class;
//        Field list = demoClass.getDeclaredField("list");
//        Type genericType = list.getGenericType();
//        System.out.println(genericType);
//
//        //判断获取到的genericType是不是参数化类型(泛型)
//        if (genericType instanceof ParameterizedType) {
//            System.out.println("参数化类型");
//            //将type转成parameterizedType类型
//            ParameterizedType parameterizedType = (ParameterizedType) genericType;
//            //将parameterizedType类型转成ActualTypeArgument类型
//            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
//            for (Type actualTypeArgument : actualTypeArguments) {
//                //将该类型转换为class类型调用getSimpleName方法输出标准类型名字
//                System.out.println(((Class)actualTypeArgument).getSimpleName());
//            }
//        }

//        //获取成员方法的参数泛型
//        Class clazz=Demo.class;
//        Method test = clazz.getMethod("test", List.class, Map.class);//获得方法
//        //获得泛型参数数组
//        Type[] genericParameterTypes = test.getGenericParameterTypes();
//        for(Type genericParameterType:genericParameterTypes){
//            //判断参数是否是参数化类型
//            if(genericParameterType instanceof ParameterizedType){
//                //是的话进行强转
//                ParameterizedType parameterizedType = (ParameterizedType) genericParameterType;
//
//                //获得泛型的参数类型
//                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
//                for(Type actualTypeArgument:actualTypeArguments){
//                    //转成Class类调用getSimpleName方法输出
//                    System.out.println(((Class)actualTypeArgument).getSimpleName());
//                }
//            }
//        }

        //获取方法返回值的泛型
        Class clazz=Demo.class;
        Method getMap = clazz.getMethod("getMap");
        Type genericReturnType = getMap.getGenericReturnType();
        if(genericReturnType instanceof ParameterizedType){
            ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for(Type actualTypeArgument : actualTypeArguments){
                System.out.println(((Class)actualTypeArgument).getSimpleName());
            }
        }
    }
}
class Demo{
    private List<String>list=new ArrayList<String>();
    public void test(List<String>list, Map<String,Student> map){}
    public Map<String,Student> getMap(){return null;}
}