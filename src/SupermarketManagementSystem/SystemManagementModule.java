package SupermarketManagementSystem;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 系统管理模块
 * 该模块包括收银员管理、日志管理、返回上一级
 */
public class SystemManagementModule {
    public enum systemManagementChoices {
        CASHIERMANAGEMENT, LOGMANAGEMENT, BACK
    }

    //系统模块主界面
    public static void systemManagement() throws IOException, ClassNotFoundException, InterruptedException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        loop:
        while (true) {
            System.out.println("------------系 统 管 理 模 块------------");
            System.out.println("1.收 银 员 管 理");
            System.out.println("2.日 志 管 理");
            System.out.println("3.返 回 上 一 级");
            System.out.println("------------系 统 管 理 模 块------------");
            System.out.println("请输入你的选择:");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.next();
            systemManagementChoices choice = getModuleChoice(input);
            switch (choice) {
                case CASHIERMANAGEMENT:
                    CashierManagement.cashierManagement();
                    break;
                case LOGMANAGEMENT:
                    LogManagement.logManagement();
                    break;
                case BACK:
                    System.out.println("返回上一级");
                    break loop;
            }
        }
    }

    //获得模块枚举
    public static systemManagementChoices getModuleChoice(String choice) {
        if (choice.equals("1")) {
            return systemManagementChoices.CASHIERMANAGEMENT;
        } else if (choice.equals("2")) {
            return systemManagementChoices.LOGMANAGEMENT;
        } else if (choice.equals("3")) {
            return systemManagementChoices.BACK;
        }
        return null;
    }
}

/**
 * 日志管理类
 * 1.查看日志
 * 2.日志记录
 */
@Anno("D:/aaa/log")
class LogManagement {
    public enum logTypes {
        VIEWTYPE("类型：查看类型"), ADDTYPE("类型：增添类型"), DELETETYPE("类型：删除类型"),
        OPERATETYPE("类型：操作类型");
        private String name;

        logTypes(String name) {
            this.name = name;
        }
    }

    static List<Log> list = new ArrayList<>();

    //日志展示
    public static void logManagement() throws IOException, ClassNotFoundException {
        Class<LogManagement> clazz = LogManagement.class;
        String value = clazz.getAnnotation(Anno.class).value();
        list = SerializeUtil.deserialize(value);

        System.out.println("----------------------------------------日 志 记 录------------------------------------------------");
        String name;
        int count = 0;
        list = list.stream().sorted(Comparator.comparingLong(value1 -> {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
            Date time;
            try {
                time = formatter.parse(value1.getDate());
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
            return time.getTime();
        })).collect(Collectors.toList());
        for (Log log1 : list) {
            count++;
            int type = log1.getLogType();
            logTypes logType = getLogType(type);
            if (logType == null) {
                name = "类型：无";
            }
            String flag = log1.isSuccess() ? "成功" : "失败";
            name = logType.name;
            System.out.printf(
                    "%-3s %20s %10s %5s %20s %10s %n",
                    log1.getId(), log1.getDate(), log1.getTitle(), flag, log1.getDescription(),
                    name
            );
        }
        System.out.println("----------------------------------------日 志 记 录------------------------------------------------");
        System.out.println("    共计" + count + "条记录");
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        String time = formatter.format(date);
        LogManagement.addLog(new Log(" ", "日志管理模块日志", "查看日志 :查看了所有日志记录",
                time, true, 1));
    }

    //记录日志
    public static void addLog(Log log) throws IOException {
        Class<?> aClass = log.getClass();
        String[] split = aClass.getName().split("\\.");
        String name = split[split.length - 1];

        Class<LogManagement> clazz = LogManagement.class;
        String value = clazz.getAnnotation(Anno.class).value();

        File file = new File(value);
        File[] files = file.listFiles();
        int i = 0;
        for (File listFile : files) {
            i += 1;
        }
        log.setId(new StringBuffer().append(i + 1).toString());
        ObjectOutputStream oos = new ObjectOutputStream
                (new FileOutputStream(value + "/" + name + (i + 1) + ".hh"));
        oos.writeObject(log);
        oos.close();
    }

    //获得枚举
    public static logTypes getLogType(int type) {
        if (type == 1) {
            return logTypes.VIEWTYPE;
        } else if (type == 2) {
            return logTypes.ADDTYPE;
        } else if (type == 3) {
            return logTypes.DELETETYPE;
        } else if (type == 4) {
            return logTypes.OPERATETYPE;
        }
        return null;
    }
}

/**
 * 收银员管理类：
 * 1.查看收银员列表
 * 2.增加收银员
 * 3.移除收银员
 * 4.返回上一级等功能
 */
@Anno("D:/aaa/cashier")
class CashierManagement {
    static List<Cashier> cashierList = new ArrayList<>();

    public enum cashierManagementChoices {
        CASHIERLIST, ADDCASHIER, REMOVECASHIER, BACK

    }

    //【收银员管理】
    public static void cashierManagement() throws IOException, ClassNotFoundException, InterruptedException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        Class<CashierManagement> clazz = CashierManagement.class;
        Anno annotation = clazz.getAnnotation(Anno.class);
        String value = annotation.value();
        cashierList = SerializeUtil.deserialize(value);
        //该部分包括收银员列表、新增收银员、移除收银员、返回上一级
        loop:
        while (true) {
            System.out.println("------------收 银 员 管 理 模 块------------");
            System.out.println("1.收 银 员 列 表");
            System.out.println("2.新 增 收 银 员");
            System.out.println("3.移 除 收 银 员");
            System.out.println("4.返 回 上 一 级");
            System.out.println("------------收 银 员 管 理 模 块------------");
            System.out.println("请输入你的选择:");
            Scanner scanner = new Scanner(System.in);
            String input = scanner.next();
            cashierManagementChoices choice = getChoice(input);
            if (choice == null) {
                System.out.println("输入错误");
                continue;
            }
            switch (choice) {
                case CASHIERLIST:
                    showCashierList();
                    break;
                case ADDCASHIER:
                    addCashier(value);
                    cashierList = SerializeUtil.deserialize(value);
                    break;
                case REMOVECASHIER:
                    removeCashier(value);
                    break;
                case BACK:
                    System.out.println("将返回上一级");
                    TimeUnit.MILLISECONDS.sleep(500);
                    break loop;
            }
        }
    }

    //展示收银员列表
    public static void showCashierList() throws IOException {
        System.out.println("----------------------------------------收 银 员 列 表------------------------------------------------");
        System.out.printf(
                " %-5s  %13s  %10s  %5s  %5s %7s  %12s %20s %n",
                "ID", "账号", "密码", "性别", "年龄", "姓名", "联系方式", "地址"
        );
        for (Cashier cashier : cashierList) {
            System.out.printf(
                    " %-5s  %15s  %11s  %6s  %6s %8s  %14s %20s%n",
                    cashier.getId(), cashier.getAccount(), cashier.getPassword(), cashier.getGender(),
                    cashier.getAge(), cashier.getName(), cashier.getPhoneNumber(), cashier.getAddress()
            );
        }
        System.out.println("----------------------------------------收 银 员 列 表------------------------------------------------");
        System.out.println("     共计" + cashierList.size() + "条数据");
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        String time = formatter.format(date);
        LogManagement.addLog(new Log(" ", "收银员管理模块日志", "查看了所有收银员 :查看了所有收银员的信息",
                time, true, 1));
    }

    //增加收银员
    public static void addCashier(String value) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入新增收银员的信息：");
        String id = new StringBuffer().append(cashierList.size() + 1).toString();
        System.out.println("账号：");
        String account = scanner.next();
        if (isExistCashier(account)) {
            System.out.println("账号已存在");
            return;
        }
        System.out.println("密码：");
        String password = scanner.next();
        System.out.println("性别：");
        String gender = scanner.next();
        System.out.println("年龄:");
        int age;
        while (true) {
            age = scanner.nextInt();
            if (age >= 18 && age <= 50) {
                break;
            }
            System.out.println("该年龄不符合招聘要求，请重新输入:");
        }
        System.out.println("姓名:");
        String name = scanner.next();
        System.out.println("联系方式:");
        String phoneNumber;
        String regex = "[1]\\d{10}";
        while (true) {
            phoneNumber = scanner.next();
            boolean matches = phoneNumber.matches(regex);
            if (matches) {
                break;
            }
            System.out.println("手机号格式有误，重新输入:");
        }
        System.out.println("地址：");
        String address = scanner.next();
        cashierList.add(new Cashier(id, account, password, name, gender, age, phoneNumber, address));
        SerializeUtil.serialize(value, cashierList);
        System.out.println("添加成功");
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        String time = formatter.format(date);
        LogManagement.addLog(new Log(" ", "收银员管理模块日志", "添加收银员   :添加了一个收银员：" + id,
                time, true, 2));

    }

    //移除收银员
    public static void removeCashier(String value) throws IOException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        System.out.println("请输入要移除的收银员id:");
        Scanner sc = new Scanner(System.in);
        String id;
        int index;
        while (true) {
            id = sc.next();
            index = getIndex(id);
            if (index < 0) {
                System.out.println("输入的收银员id不存在，请重新输入:");
                continue;
            }
            break;
        }
        cashierList.remove(index);
        UpdateDataUtil.updateData(value,cashierList);
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        String time = formatter.format(date);
        LogManagement.addLog(new Log(" ", "收银员管理模块日志", "删除收银员    :删除了ID为" + id + "的收银员",
                time, true, 3));
    }


    //获得输入id在集合中的索引
    public static int getIndex(String id) {
        for (int i = 0; i < cashierList.size(); i++) {
            if (id.equals(cashierList.get(i).getId())) {
                return i;
            }
        }
        return -1;
    }

    //判断是否存在该收银员
    public static boolean isExistCashier(String account) {
        boolean b = cashierList.stream().map(Cashier::getAccount).anyMatch(x -> x.equals(account));
        return b;
    }

    //获得枚举
    public static cashierManagementChoices getChoice(String choice) {
        if (choice.equals("1")) {
            return cashierManagementChoices.CASHIERLIST;
        } else if (choice.equals("2")) {
            return cashierManagementChoices.ADDCASHIER;
        } else if (choice.equals("3")) {
            return cashierManagementChoices.REMOVECASHIER;
        } else if (choice.equals("4")) {
            return cashierManagementChoices.BACK;
        }
        return null;
    }

}