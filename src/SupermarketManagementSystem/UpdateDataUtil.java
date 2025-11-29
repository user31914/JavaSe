package SupermarketManagementSystem;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/**
 * 更新各个对象集合的数据
 * 例如：增删改查后及时对数据进行更新
 */
public class UpdateDataUtil {
    public  static <E>void updateData(String value, List<E> list) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException, IOException {
        E e=list.get(0);
        if( e instanceof ProductType){
            Class<ProductType> clazz = ProductType.class;
            Method setTypeID = clazz.getDeclaredMethod("setTypeID", String.class);
            for (int i = 0; i < list.size(); i++) {
                setTypeID.invoke(list.get(i),(i+1)+"");
            }
        }
        else if( e instanceof Product){
            Class<Product> clazz = Product.class;
            Method setId = clazz.getDeclaredMethod("setId", String.class);
            for (int i = 0; i < list.size(); i++) {
                setId.invoke(list.get(i),(i+1)+"");
            }
        }
        else if( e instanceof Cashier){
            Class<Cashier> clazz = Cashier.class;
            Method setId = clazz.getDeclaredMethod("setId", String.class);
            for (int i = 0; i < list.size(); i++) {
                setId.invoke(list.get(i),(i+1)+"");
            }
        }
        File file = new File(value);
        File[] files = file.listFiles();
        for (File file1 : files) {
            file1.delete();
        }
        SerializeUtil.serialize(value, list);
    }
}
