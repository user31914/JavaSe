package SupermarketManagementSystem;


import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 商品管理模块
 * 该模块包括商品管理、商品类型管理、返回上一级
 */
public class  ProductManagementModule {
    public enum choices {
        PRODUCTMANAGEMENT, PRODUCTTYPEMANAGEMENT, BACK
    }
   //商品管理模块主界面
    public static void productManagement() throws Exception {
        loop:
        while (true) {
            System.out.println("------------商 品 管 理 模 块------------");
            System.out.println("1.商 品 管 理");
            System.out.println("2.商 品 类 型 管 理");
            System.out.println("3.返 回 上 一 级");
            System.out.println("------------商 品 管 理 模 块------------");
            System.out.println("请输入你的选择:");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.next();
            choices choice = getChoice(input);
            if (choice == null) {
                System.out.println("输入错误");
                continue;
            }
            switch (choice) {
                case PRODUCTMANAGEMENT:
                    ProductManagement.productManagement();
                    break;
                case PRODUCTTYPEMANAGEMENT:
                    ProductTypeManagement.productTypeManagement();
                    break;
                case BACK:
                    System.out.println("将返回上一级");
                    TimeUnit.MILLISECONDS.sleep(500);
                    break loop;
            }
        }
    }

    //获得枚举
    public static choices getChoice(String choice) {
        if (choice.equals("1")) {
            return choices.PRODUCTMANAGEMENT;
        } else if (choice.equals("2")) {
            return choices.PRODUCTTYPEMANAGEMENT;
        } else if (choice.equals("3")) {
            return choices.BACK;
        }
        return null;
    }
}


/**
 * 商品管理类
 * 实现功能：
 * 1.展示商品列表
 * 2.新增商品
 * 3.移除商品
 * 4.修改商品价格
 * 5.商品入库
 * 6.商品出库
 */
@Anno("D:/aaa/product")
class  ProductManagement {
     static List<Product>products=new ArrayList<>();
    public enum choices {
        PRODUCTLIST, ADDPRODUCT,REMOVEPRODUCT,MODIFYPRODUCT,INBOUND,OUTBOUND,BACK
    }

    //商品管理主界面
    public static void productManagement() throws InterruptedException, IOException, ClassNotFoundException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        Class<ProductManagement> clazz = ProductManagement.class;
        Anno annotation = clazz.getAnnotation(Anno.class);
        String value = annotation.value();
        products= SerializeUtil.deserialize(value);
        loop:
        while (true) {
            System.out.println("------------商 品 管 理 ------------");
            System.out.println("1.商 品 列 表");
            System.out.println("2.新 增 商 品");
            System.out.println("3.移 除 商 品");
            System.out.println("4.修 改 商 品");
            System.out.println("5.商 品 入 库");
            System.out.println("6.商 品 出 库");
            System.out.println("7.返 回 上 一 级");
            System.out.println("------------商 品 管 理 ------------");
            System.out.println("请输入你的选择:");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.next();
           choices choice = getChoice(input);
            if (choice == null) {
                System.out.println("输入错误");
                continue;
            }
            switch (choice) {
                case PRODUCTLIST:
                    showProductList();
                    break;
                case ADDPRODUCT:
                    addProduct(value);
                    break;
                case REMOVEPRODUCT:
                    removeProduct(value);
                    break;
                case MODIFYPRODUCT:
                    modifyPrice(value);
                    break;
                case INBOUND:
                    inboundProduct(value);
                    break;
                case OUTBOUND:
                    outboundProduct(value);
                    break;
                case BACK:
                    System.out.println("将返回上一级");
                    TimeUnit.MILLISECONDS.sleep(500);
                    break loop;
            }
        }
    }

    //展示商品列表
    public static void showProductList() throws IOException {
        System.out.println("----------------------------------------------商 品 列 表-----------------------------------");
        System.out.printf(
                " %-5s  %9s  %15s  %15s  %15s %n",
                "编号", "名称", "价格", "数量", "所属类别"
        );
        for (Product product : products) {
            System.out.printf( " %-5s  %10s  %15s  %15s  %15s %n",
                    product.getId(),product.getName(),product.getPrice()+"￥",product.getCount(),product.getTypeID());
        }
        System.out.println("----------------------------------------------商 品 列 表-----------------------------------");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","查看商品  ：查看了所有商品信息"
                ,
                sdf.format(new Date()),true,1  ));
    }

    //添加商品
    public static void addProduct(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入新增商品的信息：");
        String id = new StringBuffer().append(products.size() + 1).toString();
        System.out.println("商品名称:");
        String name = scanner.next();
        int index = isExist(name);
        if (index>=0) {
            System.out.println("输入的商品名称存在，请输入增加该商品的数量：");
            int count=scanner.nextInt();
            products.get(index).setCount(count+products.get(index).getCount());
          UpdateDataUtil.updateData(value,products);
            System.out.println("添 加 成 功");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
            LogManagement.addLog(new Log("","商品管理模块日志","添加商品     ：添加的商品:"
                    +name+"存在,数量增加了："+count,
                  sdf.format(new Date()),true,2  ));
            return;
        }
        System.out.println("价格:");
        BigDecimal price= scanner.nextBigDecimal();
        System.out.println("数量:");
        int count=scanner.nextInt();
        System.out.println("商品类型:");
        String typeID=scanner.next();
        products.add(new Product(id,name,price,count,typeID));
      UpdateDataUtil.updateData(value,products);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","添加商品  ：添加了商品:"
                +name,
                sdf.format(new Date()),true,2  ));

        products= SerializeUtil.deserialize(value);

        //判断添加的商品的类型是否存在，不存在则添加该类型至商品类型列表
        Class<?> clazz = ProductTypeManagement.class;
        String value1 = clazz.getAnnotation(Anno.class).value();
        List<ProductType> list = SerializeUtil.deserialize(value1);
        boolean b = list.stream().map(ProductType::getTypeName).allMatch(y -> y.equals(typeID));
        if (!b) {
            list.add(new ProductType((list.size()+1)+"",typeID));
            UpdateDataUtil.updateData(value1,list);
        }
        System.out.println("添 加 成 功");
    }

    //删除商品
    public static void removeProduct(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        System.out.println("请输入要移除的商品id:");
        int index=checkID();
        if(index<0){
            return;
        }
        products.remove(index);
        UpdateDataUtil.updateData(value,products);
        SimpleDateFormat sdf=new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","移除商品：移除的商品编号为："+products.get(index).getId(),
               sdf.format(new Date()),true,3 ));
        products= SerializeUtil.deserialize(value);
        System.out.println("移 除 成 功");
    }

    //修改商品
    public static void modifyPrice(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改商品的id:");
        int index=checkID() ;
        if (index<0) {
            return;
        }
           System.out.println("输入要修改的价格:");
           BigDecimal price = sc.nextBigDecimal();
           products.get(index).setPrice(price);
           SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
           LogManagement.addLog(new Log("","商品管理模块日志","修改商品  ：修改了id为"+
                   products.get(index).getId()+"的商品价格",
                   sdf.format(new Date()),true,4  ));
           UpdateDataUtil.updateData(value,products);
           System.out.println("修 改 成 功");
        products= SerializeUtil.deserialize(value);
    }

    //商品入库
    public static void inboundProduct(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要入库商品的id:");

        int index =checkID();
        if (index<0) {
            return;
        }
            System.out.println("输入要入库商品的数量:");
            int count=sc.nextInt();
            products.get(index).setCount(products.get(index).getCount()+count);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
            LogManagement.addLog(new Log("","商品管理模块日志","商品入库  ：商品id为"+
                    products.get(index).getId()+"的商品入库",
                    sdf.format(new Date()),true,4  ));
            UpdateDataUtil.updateData(value,products);
            System.out.println("入 库 成 功");
        products= SerializeUtil.deserialize(value);

    }

    //商品出库
    public static void outboundProduct(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要出库商品的id:");
        int index =checkID();
        if (index<0) {
            return;
        }
        int inventory=products.get(index).getCount();
        System.out.println(products.get(index).getName()+"有"+products.get(index).getCount()+"件");
        System.out.println("输入要出库商品的数量:");
        int count;
        while(true){
            count=sc.nextInt();
            if(count>inventory){
                System.out.println("库存只有"+inventory+"件,库存不足"+count+"件");
                System.out.println("请重新输入:");
            }
            else {
                break;
            }
        }
        products.get(index).setCount(inventory-count);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","商品出库  ：商品id为"+
                products.get(index).getId()+"的商品出库",
                sdf.format(new Date()),true,4  ));
        UpdateDataUtil.updateData(value,products);
        System.out.println("出 库 成 功");
        products= SerializeUtil.deserialize(value);
    }

    //检查ID值
    public static int checkID() throws IOException {
        Scanner sc = new Scanner(System.in);
        String id ;
        int index ;
        while(true) {
            id = sc.next();
            index = getIndex(id);
            if (index < 0) {
                System.out.println("不存在该商品id");
                System.out.println("是否重新输入？y/n");
                String s;
                //判定输入是否是y/n
                while (true) {
                    s = sc.next();
                    if (s.equalsIgnoreCase("y") || s.equalsIgnoreCase("n")) {
                        break;
                    }
                    System.out.println("输入错误，重新输入:");
                }
                if (s.equalsIgnoreCase("y")) {
                    System.out.println("重新输入:");
                    continue;
                }
                else {
                    return -1;
                }
            }
            else{
                break;
            }
        }
        return index;
    }

    //获得索引
    public static int getIndex(String id) {
        for (int i = 0; i < products.size(); i++) {
            if (id.equals(products.get(i).getId())) {
                return i;
            }
        }
        return -1;
    }

    //判断商品是否存在，存在返回所在位置索引
    public static int isExist(String productName){
        for (int i = 0; i < products.size(); i++) {
            String name=products.get(i).getName();
            if(name.equals(productName)){
                return i;
            }
        }
        return -1;
    }

    //获得枚举
    public static choices getChoice(String choice) {
        if (choice.equals("1")) {
            return choices.PRODUCTLIST;
        } else if (choice.equals("2")) {
            return choices.ADDPRODUCT;
        } else if (choice.equals("3")) {
            return choices.REMOVEPRODUCT;
        }
        else if (choice.equals("4")) {
            return choices.MODIFYPRODUCT;
        }
        else if (choice.equals("5")) {
            return choices.INBOUND;
        }
        else if (choice.equals("6")) {
            return choices.OUTBOUND;
        }
        else if (choice.equals("7")) {
            return choices.BACK;
        }
        return null;
    }
}

/**
 * 商品类别管理类
 * 实现功能：
 * 1.展示商品类别列表
 * 2.新增商品类别
 * 3.移除商品类别
 */
@Anno("D:/aaa/productType")
class ProductTypeManagement{
    static List<ProductType>types=new ArrayList<>();
    public enum choices {
        TYPELIST,ADDTYPE,REMOVETYPE,BACK
    }

    //商品类型管理主界面
    public static void productTypeManagement() throws IOException, ClassNotFoundException, InterruptedException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        Class<?> clazz = ProductTypeManagement.class;
        Anno annotation = clazz.getAnnotation(Anno.class);
        String value = annotation.value();
        types= SerializeUtil.deserialize(value);
        loop:
        while (true) {
            System.out.println("------------商 品 类 型 管 理 ------------");
            System.out.println("1.商 品 类 型 列 表");
            System.out.println("2.新 增 商 品 类 型");
            System.out.println("3.移 除 商 品 类 型");
            System.out.println("4.返 回 上 一 级");
            System.out.println("------------商 品 类 型 管 理  ------------");
            System.out.println("请输入你的选择:");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.next();
            choices choice = getChoice(input);
            if (choice == null) {
                System.out.println("输入错误");
                continue;
            }
            switch (choice) {
                case TYPELIST:
                    showProductType();
                    break;
                case ADDTYPE:
                    addProductType(value);
                    break;
                case REMOVETYPE:
                    removeProductType(value);
                    break;
                case BACK:
                    System.out.println("将返回上一级");
                    TimeUnit.MILLISECONDS.sleep(500);
                    break loop;
            }
        }
    }

    //展示商品类型信息
    public static void showProductType() throws IOException {
        System.out.println("---------------------商 品 类 型 列 表--------------------");
        System.out.printf(
                " %-5s  %9s %n",
                "ID", "名称"
        );
        for (ProductType type : types) {
            System.out.printf( " %-5s  %10s  %n",
              type.getTypeID(),type.getTypeName());
        }
        System.out.println("---------------------商 品 类 型 列 表--------------------");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","查看商品类型  ：查看了所有商品类型信息"
                ,
                sdf.format(new Date()),true,1  ));
    }

    //添商品类型
    public static void addProductType(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        System.out.println("请输入添加的商品类型编号:");
        Scanner scanner = new Scanner(System.in);
        String id;
        while (true) {
            id = scanner.next();
            if(getIndex(id)>=0){
                System.out.println("输入的商品类型编号存在");
                return;
            }
            else{
                break;
            }
        }
        System.out.println("请输入添加商品类型的名称");
        String name = scanner.next();
        types.add(new ProductType(id,name));
        UpdateDataUtil.updateData(value,types);
        types= SerializeUtil.deserialize(value);
        System.out.println("添 加 成 功");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","添加商品类型  ：移除了"+name+"类型"
                ,
                sdf.format(new Date()),true,2  ));
    }

    //移除商品类型
    public static void removeProductType(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入删除商品类别的编号:");
        int index = checkID();
        if(index<0){
            return;
        }
        String type=types.get(index).getTypeName();
        types.remove(index);
        UpdateDataUtil.updateData(value,types);

        //获得Product的注解值，将移除的商品类别的商品也移除
        Class<ProductManagement> clazz = ProductManagement.class;
        String value1 = clazz.getAnnotation(Anno.class).value();
        List<Product> list = SerializeUtil.deserialize(value1);

        //stream流过滤
        List<Product> collect = list.stream().filter(p -> {
            boolean equals = p.getTypeID().equals(type);
            return !equals;
        }).collect(Collectors.toList());
        UpdateDataUtil.updateData(value1,collect);
        System.out.println("移 除 成 功");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("","商品管理模块日志","移除商品类型  ：移除了"+type+"类型"
                ,
                sdf.format(new Date()),true,3  ));
    }

    //检查ID值
    public static int checkID() throws IOException {
        Scanner sc = new Scanner(System.in);
        String id ;
        int index ;
        while(true) {
            id = sc.next();
            index = getIndex(id);
            if (index < 0) {
                System.out.println("存在该商品类型id");
                System.out.println("是否重新输入？y/n");
                String s;
                //判定输入是否是y/n
                while (true) {
                    s = sc.next();
                    if (s.equalsIgnoreCase("y") || s.equalsIgnoreCase("n")) {
                        break;
                    }
                    System.out.println("输入错误，重新输入:");
                }
                if (s.equalsIgnoreCase("y")) {
                    System.out.println("重新输入:");
                    continue;
                }
                else {
                    return -1;
                }
            }
            else{
                break;
            }
        }
        return index;
    }


    //获得索引
    public static int getIndex(String productTypeID){
        for (int i = 0; i < types.size(); i++) {
            String id=types.get(i).getTypeID();
            if(id.equals(productTypeID)){
                return i;
            }
        }
        return -1;
    }

    //获得枚举
    public static choices getChoice(String choice) {
        if (choice.equals("1")) {
            return choices.TYPELIST;
        } else if (choice.equals("2")) {
            return choices.ADDTYPE;
        } else if (choice.equals("3")) {
            return choices.REMOVETYPE;
        }
        else if (choice.equals("4")) {
            return choices.BACK;
        }
        return null;
    }
}