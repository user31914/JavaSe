package SupermarketManagementSystem;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 用户登录
 * 用户只有登录成功才能操作其他模块的功能
 * 并且开启两个额外线程
 * 一个线程记录销售的物品
 * 一个线程记录库存总物品
 */
public class UserLogin {
    public static void main(String[] args) throws Exception {
        ReentrantLock lock = new ReentrantLock();
        new Thread(()->{
            System.out.println("超市收银系统用户登录");
            try {
                login();
            } catch (Exception e) {
                //throw new RuntimeException(e);
            }
        }).start();

        ScheduledExecutorService thread1 = Executors.newScheduledThreadPool(1);
        thread1.scheduleAtFixedRate(()->{
                String value = ProductManagement.class.getAnnotation(Anno.class).value();
            List<Product> list = null;
            try {
                list = SerializeUtil.deserialize(value);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {

            }
            int count=0;
                BigDecimal bd=new BigDecimal(0);
                for(Product p:list){
                    BigDecimal multiply = p.getPrice().multiply(new BigDecimal(count));
                    bd=bd.add(multiply);
                    count+=p.getCount();
                }
            System.out.println("----------------------统计报表1--------------------------------");
                System.out.println("当前物品总数:"+count+",物品总金额是: "+bd+",均价是:"+
                        bd.divide(new BigDecimal(count),2,BigDecimal.ROUND_HALF_UP));
            System.out.println("-----------------------统计报表1--------------------------------");

        },1, 1,TimeUnit.MINUTES);
        ScheduledExecutorService thread2 = Executors.newScheduledThreadPool(1);
        thread2.scheduleAtFixedRate(()->{
            String value = CashierModule.class.getAnnotation(Anno.class).value();
            List<Order> list = null;
            try {
                list = SerializeUtil.deserialize(value);
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (ClassNotFoundException e) {

            }
            int count=0;
            BigDecimal totalPrice=new BigDecimal(0);
            for(Order o:list){
                Map<String, Integer> product = o.getProduct();
                Set<Map.Entry<String, Integer>> entries = product.entrySet();
                for (Map.Entry<String, Integer> entry : entries) {
                    count+=entry.getValue();
                }
                totalPrice=o.getTotalPrice().add(totalPrice);
            }
            System.out.println("----------------------统计报表2--------------------------------");
            System.out.println("当前销售总数:"+count+",销售物品总金额是: "+totalPrice+",均价是:"+
                    totalPrice.divide(new BigDecimal(count),2,BigDecimal.ROUND_HALF_UP));
            System.out.println("----------------------统计报表2--------------------------------");
        },1,1, TimeUnit.MINUTES);

    }

    //登录
    public static void login() throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户账号和密码:");
       while(true){
           System.out.println("账号:");
           String username = sc.next();
           System.out.println("密码:");
           String password = sc.next();
           boolean exist = isExist(username, password);
           if (exist) {
               System.out.println(username+"正在登录...");
               TimeUnit.SECONDS.sleep(1);
               System.out.println("登录成功");
              MainMenu.mainMenu();
              break;
           }
           else {
               System.out.println("登录失败");
               System.out.println("是否重新登录? y/n");
               String answer = sc.next();
               if (answer.equalsIgnoreCase("y")) {
                   continue;
               }
               if (answer.equalsIgnoreCase("n")) {
                   System.out.println("退出");
                   break;
               }
           }
       }
    }

    //校验登录账号和密码
    public static boolean  isExist(String username,String password)  {
     ResourceBundle rb = ResourceBundle.getBundle("db");
    try {
        if(password.equals(rb.getString(username))){
            return true;
        }

    }
    catch (Exception e){
        return false;
    }
        return false;
    }
}
