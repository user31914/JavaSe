package SupermarketManagementSystem;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

/**
 * 收银管理模块
 * 1.收银员成功登录后才能操作其他功能
 * 2.功能包括：新增订单、查询订单列表、移除订单、查找订单、返回上一级
 */
@Anno("D:/aaa/order")
public class CashierModule {
    static List<Order> orders = new ArrayList<Order>();

    //该模块包括收银员登录、新增订单、订单列表、移除订单、查找订单、返回上一级
    public enum systemManagementChoices {
        CASHIERLOGIN, ADDNEWORDER, ORDERLIST, REMOVEORDER, FINDORDER, BACK
    }

    //收银员登录
    public static void cashierLogin() throws IOException, ClassNotFoundException, InterruptedException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        Class<?> clazz = CashierManagement.class;
        String value = clazz.getAnnotation(Anno.class).value();
        List<Cashier> cashiers = SerializeUtil.deserialize(value);
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入您的收银员账号：");
        String account = sc.next();
        System.out.println("请输入您的密码：");
        String password = sc.next();
        String str = isCorrect(account, password, cashiers);
        if (str.equals("-1")) {
            System.out.println("登录失败");
            return;
        }
        System.out.println("正在登录中...");
        int index = getIndex(account, cashiers);
        String id = cashiers.get(index).getId();
        TimeUnit.MILLISECONDS.sleep(500);
        System.out.println("登录成功，欢迎您：" + str);
        TimeUnit.MILLISECONDS.sleep(300);
        cashierModuleManagement(id);
    }

    //校验账号密码
    public static String isCorrect(String account, String password, List<Cashier> cashiers) {
        int index = getIndex(account, cashiers);
        if (index == -1) {
            return "-1";
        }
        String password1 = cashiers.get(index).getPassword();
        if (password.equals(password1)) {
            return cashiers.get(index).getName();
        }
        return "-1";
    }

    //获得该账号所在位置
    public static int getIndex(String account, List<Cashier> cashiers) {
        for (int i = 0; i < cashiers.size(); i++) {
            if (cashiers.get(i).getAccount().equals(account)) {
                return i;
            }
        }
        return -1;
    }

    //模块主界面
    public static void cashierModuleManagement(String id) throws InterruptedException, IOException, ClassNotFoundException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        String value = CashierModule.class.getAnnotation(Anno.class).value();
        orders = SerializeUtil.deserialize(value);
        loop:
        while (true) {
            System.out.println("------------收 银 模 块------------");
            System.out.println("1.新 增 订 单");
            System.out.println("2.订 单 列 表");
            System.out.println("3.移 除 订 单");
            System.out.println("4.查 找 订 单");
            System.out.println("5.返 回");
            System.out.println("------------收 银 模 块------------");
            System.out.println("请输入你的选择:");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.next();
            systemManagementChoices choice = getChoice(input);
            if (choice == null) {
                System.out.println("输入错误");
                continue;
            }
            switch (choice) {
                case ADDNEWORDER:
                    addNewOrder(id);
                    break;
                case ORDERLIST:
                    showOrderList();
                    break;
                case REMOVEORDER:
                    removeOrder(value);
                    break;
                case FINDORDER:
                    findOrder();
                    break;
                case BACK:
                    System.out.println("将返回上一级");
                    TimeUnit.MILLISECONDS.sleep(500);
                    break loop;
            }
        }
    }

    //新增订单
    public static void addNewOrder(String id) throws IOException, ClassNotFoundException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        Class<?> clazz = ProductManagement.class;
        String value = clazz.getAnnotation(Anno.class).value();
        List<Product> list = SerializeUtil.deserialize(value);
        System.out.println("----------------------------------------------商 品 列 表-----------------------------------");
        System.out.printf(
                " %-5s  %9s  %15s  %15s  %15s %n",
                "编号", "名称", "价格", "数量", "所属类别"
        );
        for (Product product : list) {
            System.out.printf( " %-5s  %10s  %15s  %15s  %15s %n",
                    product.getId(),product.getName(),product.getPrice()+"￥",product.getCount(),product.getTypeID());
        }
        System.out.println("----------------------------------------------商 品 列 表-----------------------------------");
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入商品编号:");
        int i = checkID(list);
        if (i == -1) {
            return;
        }
        Product product = list.get(i);
        int num = product.getCount();
        System.out.println(product.getName() + "库存为:" + num + "件");
        System.out.println("请输入商品数量:");
        int count = sc.nextInt();
        if (count > num) {
            System.out.println("商品不足" + count + "件");
            return;
        }
        //计算价格,添加订单
        BigDecimal bd = product.getPrice().multiply(new BigDecimal(count));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        String time = sdf.format(new Date());
        String orderId = new Date().getTime() + "";
        Map<String, Integer> hm = new HashMap<>();
        hm.put(product.getId(), count);
        orders.add(new Order(orderId, id, hm, bd, time));
        String value1 = CashierModule.class.getAnnotation(Anno.class).value();
        UpdateDataUtil.updateData(value1, orders);

        //减少库存
        list.get(i).setCount(num - count);
        UpdateDataUtil.updateData(value, list);

        LogManagement.addLog(new Log("", "收银模块日志", "新增订单  ：添加了商品订单"
                ,
                sdf.format(new Date()), true, 2));
        orders = SerializeUtil.deserialize(value1);
        System.out.println("添 加 成 功");
    }

    //移除订单
    public static void removeOrder(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException, ClassNotFoundException {
        System.out.println("请输入要移除的订单号：");
        Scanner sc =new Scanner(System.in);
        String id=sc.next();
        int orderIndex = getOrderIndex(id);
        if(orderIndex<0){
            System.out.println("未查询到该订单");
            return;
        }
        orders.remove(orderIndex);

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("", "收银模块日志", "移除订单  ：移除了订单号为" + id + "的订单信息"
                ,
                sdf.format(new Date()), true, 3));
        UpdateDataUtil.updateData(value,orders);
        orders= SerializeUtil.deserialize(value);
        System.out.println("移 除 成 功");
    }

    //根据订单id查找订单详情信息
    public static void findOrder() throws IOException, ClassNotFoundException {
        System.out.println("请输入订单号:");
        Scanner sc = new Scanner(System.in);
        String id = sc.next();
        int orderIndex = getOrderIndex(id);
        if (orderIndex<0){
            System.out.println("未查询到该订单号");
            return;
        }
         Order order=orders.get(orderIndex);
        Set<Map.Entry<String, Integer>> entries = order.getProduct().entrySet();
        String key = "";
        int count = 0;
        for (Map.Entry<String, Integer> entry : entries) {
            key = entry.getKey();
            count = entry.getValue();
        }
        System.out.printf(" %-10s %6s %8s %10s %10s %20s %n",
                "订单编号", "收银员ID", "产品ID", "产品数量", "订单总价", "收银时间"
        );
        System.out.printf(" %-6s %6s %9s %12s %17s %32s %n",
                order.getOrderID(), order.getCashierId(), key, count, order.getTotalPrice() + "￥", order.getOrderDate()
        );

        System.out.println("查 询 成 功");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("", "收银模块日志", "查询订单  ：查询了订单号为" + id + "的订单信息"
                ,
                sdf.format(new Date()), true, 1));
    }

    //检查ID值
    public static int checkID(List<Product> list) throws IOException {
        Scanner sc = new Scanner(System.in);
        String id;
        int index;
        while (true) {
            id = sc.next();
            index = getProductIndex(id, list);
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
                } else {
                    return -1;
                }
            } else {
                break;
            }
        }
        return index;
    }

    //获得订单在订单列表的位置
    public static int getOrderIndex(String id) {
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderID().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    //获得商品id所在位置
    public static int getProductIndex(String id, List<Product> list) {
        for (int i = 0; i < list.size(); i++) {
            if (id.equals(list.get(i).getId())) {
                return i;
            }
        }
        return -1;
    }

    //展示订单列表
    public static void showOrderList() throws IOException, ClassNotFoundException {
        System.out.printf(" %-10s %6s %8s %10s %10s %20s %n",
                "订单编号", "收银员ID", "产品ID", "产品数量", "订单总价", "收银时间"
        );
        for (int i = 0; i < orders.size(); i++) {
            Order o = orders.get(i);
            Set<Map.Entry<String, Integer>> entries = o.getProduct().entrySet();
            String key = "";
            int count = 0;
            for (Map.Entry<String, Integer> entry : entries) {
                key = entry.getKey();
                count = entry.getValue();
            }
            System.out.printf(" %-6s %6s %9s %12s %17s %32s %n",
                    o.getOrderID(), o.getCashierId(), key, count, o.getTotalPrice() + "￥", o.getOrderDate()
            );
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        LogManagement.addLog(new Log("", "收银模块日志", "查看订单列表  ：查看了所有商品订单"
                ,
                sdf.format(new Date()), true, 1));
    }

    //获得枚举
    public static systemManagementChoices getChoice(String choice) {
        if (choice.equals("1")) {
            return systemManagementChoices.ADDNEWORDER;
        } else if (choice.equals("2")) {
            return systemManagementChoices.ORDERLIST;
        } else if (choice.equals("3")) {
            return systemManagementChoices.REMOVEORDER;
        } else if (choice.equals("4")) {
            return systemManagementChoices.FINDORDER;
        } else if (choice.equals("5")) {
            return systemManagementChoices.BACK;
        }
        return null;
    }
}
