package SupermarketManagementSystem;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 序列化和反序列化工具类
 * 1.对象序列化
 * 2.对象反序列化
 */
public class SerializeUtil {

    //对象序列化
    public static <E>void serialize(String dir, List<E>list) throws IOException {
        File file = new File(dir);
        file.mkdirs();
        E e = list.get(0);
        Class<?> aClass = e.getClass();
        String[] split = aClass.getName().split("\\.");
        String name=split[split.length - 1];
        for (int i = 0; i < list.size(); i++) {
            ObjectOutputStream oos = new ObjectOutputStream
                    (new FileOutputStream(dir+"/"+name+(i+1)+".hh"));
            oos.writeObject(list.get(i));
            oos.close();
        }
    }

    //对象反序列化
    public static <E> List<E> deserialize(String dir) throws IOException, ClassNotFoundException {
        List<E> list = new ArrayList<>();
        File file = new File(dir);
        File[] files = file.listFiles();
        for (File file1 : files) {
            ObjectInputStream ois=new ObjectInputStream(new FileInputStream(file1));
            list.add((E)ois.readObject());
            ois.close();
        }
        return list;
    }
}




//class YY{
//    public static void main(String[] args) throws IOException {
//        List<ProductType>list=new ArrayList<>();
//        ProductType p1=new ProductType("1","食品类");
//        ProductType p2=new ProductType("2","日用品类");
//        ProductType p3=new ProductType("3","文具类");
//        ProductType p4=new ProductType("4","水果类");
//        ProductType p5=new ProductType("5","饮料类");
//        ProductType p6=new ProductType("6","数码类");
//        list.add(p1);
//        list.add(p2);
//        list.add(p3);
//        list.add(p4);
//        list.add(p5);
//        list.add(p6);
//        serializeUtil.serialize("D:/aaa/productType",list);
//    }
//}


//class XY{
//     static List<Product>list=new ArrayList<>();
//    public static void main(String[] args) throws IOException {
//       list.add(new Product("1","小米11",new BigDecimal("5999.99"),10,"数码类"));
//        list.add(new Product("2","康师傅冰红茶",new BigDecimal("4.5"),10,"饮料类"));
//        list.add(new Product("3","新疆进口西瓜",new BigDecimal("10.0"),10,"水果类"));
//        list.add(new Product("4","中性笔",new BigDecimal("2.0"),10,"文具类"));
//        list.add(new Product("5","保温杯",new BigDecimal("60.0"),10,"日常用品类"));
//        serializeUtil.serialize("D:/aaa/product",list);
//    }
//}
//class Y{
//    public static void main(String[] args) throws IOException {
//        List<Log>list=new ArrayList<>();
//        Date date=new Date();
//        SimpleDateFormat sdf=new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
//        String time = sdf.format(date);
//        //System.out.println(format);
//       list.add(new Log("1","收银员管理模块日志","查看所有收银员：查看了所有收银员信息",time,
//               true,1 ));
//        date=new Date();
//        time = sdf.format(date);
//        //System.out.println(format);
//        list.add(new Log("2","收银员管理模块日志","添加收银员：添加了一个收银员",time,
//                true,2 ));
//
//        serializeUtil.serialize("D:/aaa/log",list);
//    }
//}

//class X{
//    public static void main(String[] args) throws IOException {
//        List<Cashier>list=new ArrayList<>();
//        list.add(new Cashier("1","20250926001","123456","李白",
//                "男",30,"13237648520","江苏省南京市和平县幸福校区"));
//        list.add(new Cashier("2","20250926002","abcdef","李商隐",
//                "男",24,"18377789998","江西省南昌市新建区蛟桥镇632号"));
//        list.add(new Cashier("3","20250926003","778899hjkff","李白",
//                "男",40,"13456987562","江西省赣州市大余县月子村"));
//        list.add(new Cashier("4","20250926004","abgfhe44","李白",
//                "男",30,"19115987412","四川省成都市很好县很好镇191号"));
//        list.add(new Cashier("5","20250926005","112233hh","李清照",
//                "女",27,"15936951234","浙江省杭州市真好县和平路54号"));
//  serializeUtil.serialize("D:/aaa/cashier",list);
//    }
//}
//class H{
    /**
     * 订单类
     * orderID:订单编号
     * cashierID:收银员ID
     * product:key为产品ID，value为产品数量
     * totalPrice:订单总价
     * orderDate:收银日期
     */
//    public static void main(String[] args) throws IOException {
//        List<Order> list = new ArrayList<>();
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
//        String format = sdf.format(new Date());
//        Map<String,Integer> hm = new HashMap<>();
//        hm.put("2", 2);
//        String id =new Date().getTime()+"";
//        list.add(new Order(id,"1",
//                hm,new BigDecimal(9.0),format));
//        serializeUtil.serialize("D:/aaa/order",list);

//    }
//}