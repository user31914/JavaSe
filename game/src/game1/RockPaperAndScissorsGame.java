package game1;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;

public class RockPaperAndScissorsGame {
    final static String REGISTER_VALUE = "1";
    final static String LOGIN_VALUE = "2";
    final static String CHECKRECORDS_VALUE = "3";
    final static String EXIT = "4";

    public void start() throws IOException, ClassNotFoundException {
        loop:
        while (true) {
            System.out.println("-------------------欢迎来到石头剪刀布游戏-------------------");
            System.out.println("请输入的选择:1.注册\t2.登录\t3.查看账号历史记录\t4.退出");
            Scanner sc = new Scanner(System.in);
            String choice = sc.next();

            switch (choice) {
                case REGISTER_VALUE:
                    register();
                    break;
                case LOGIN_VALUE:
                    login();
                    break;
                case CHECKRECORDS_VALUE:
                    System.out.println("输入用户名,格式为【大写字母+5位任意字母或数字】");
                    String name=sc.next();
                    checkRecords(name);
                    break;
                case EXIT:
                    System.out.println("退出");
                    break loop;
                default:
                    System.out.println("无此选项,重新输入");
                    break;

            }
        }


    }

    //注册
    public void register() throws IOException {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入注册名，名字开头为大写字母,后5位任意字母或数字");
            String name = sc.next();
            if(isExist(name)){
                System.out.println("该用户已注册");
                break;
            }
            String regex1 = "[A-Z][a-zA-Z0-9]{5}";
            String regex2 = "[a-zA-Z0-9]{8}";
            if (!name.matches(regex1) || name.length() != 6) {
                System.out.println("用户名格式不规范,请重新注册");
                continue;
            }
            System.out.println("请输入密码：密码长度为8位，只能是字母或数字");
            String password = sc.next();
            if (!password.matches(regex2) || password.length() != 8) {
                System.out.println("密码格式不规范,请重新注册");
                continue;
            }
            LocalDateTime.now();
            String time = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now());
            User user = new User(name, password, time);
            Serialize(user);//序列化用户对象
            System.out.println("注册成功");
            break;
        }
    }

    //登录
    public void login() throws IOException, ClassNotFoundException {
        System.out.println("请输入登录的账号和密码:");
        System.out.println("账号格式为【大写字母+5位任意字母或数字】");
        System.out.println("密码格式为【8位任意字母或数字】");
        Scanner sc = new Scanner(System.in);
        User user;
       loop: while (true) {
            System.out.println("用户名:");
            String name = sc.next();
            if (!isExist(name)) {
                System.out.println("该用户名未注册，请回主页面注册:");
                break;
            }
            while (true) {
                System.out.println("用户密码:");
                String inPassword = sc.next();
                user = deserialize(name);
                String password = user.getPassword();
                if (!password.equals(inPassword)) {
                    System.out.println("密码错误，请重新输入:");
                    continue;
                }
                System.out.println("登录成功");
                playGame(user);
                break loop;
            }
        }
    }
    //查看历史记录
    public void checkRecords(String name) throws IOException, ClassNotFoundException {
        if(!isExist(name)){
            System.out.println("该账号未注册,无法查询");
            return;
        }
        User user = deserialize(name);
        System.out.println("玩家名字为:"+user.getUserName());
        System.out.println("上次存档时间为:"+user.getRegistrationTime());
        System.out.println("玩家历史最高分数为:"+user.getStartingScore());
    }

    //开始游戏
    public void playGame(User u) throws IOException {
        int gameScore=u.getStartingScore();
        System.out.println("开始【石头】【剪刀】【布】游戏");
        System.out.println("玩家可输入以下选择:【石头】【剪刀】【布】");
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        String choices[] = {"石头", "剪刀", "布"};
        while (true) {
            System.out.println("请输入您的选择:");
            String playerChoice = sc.next();
            System.out.println("您的选择是：" + playerChoice);
            if (!isOk(playerChoice)) {
                System.out.println("输入错误，请重新输入");
                continue;
            }
            String computerChoice = choices[r.nextInt(choices.length)];
            System.out.println("计算机选择的是：" + computerChoice);
            int compare = compare(playerChoice, computerChoice);
            if (compare == 0) {
                System.out.println("平局");
            } else if (compare == 1) {
                System.out.println("你赢了,加1分");
                gameScore++;
            } else {
                System.out.println("你输了");
            }
            System.out.println("是否进行下一局? y/n");
            String answer = sc.next();
            while(true){
                if(answer.equalsIgnoreCase("y")||answer.equalsIgnoreCase("n")){
                    break;
                }
                System.out.println("输入错误,重新输入");
                answer=sc.next();
            }
            if ("y".equalsIgnoreCase(answer)) {
                continue;
            }
            if("n".equalsIgnoreCase(answer)){
                break;
            }
        }
        System.out.println("你的游戏分数是：" + gameScore);
        System.out.println("是否存档? y/n");
        String yOrn=sc.next();
        while(true){
            if(yOrn.equalsIgnoreCase("y")||yOrn.equalsIgnoreCase("n")){
                break;
            }
            System.out.println("输入错误,重新输入");
            yOrn=sc.next();
        }
        if ("n".equalsIgnoreCase(yOrn)) {
            //return
        }
       else if("y".equalsIgnoreCase(yOrn)){
           u.setRegistrationTime(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").format(LocalDateTime.now()));
           u.setStartingScore(gameScore);
           Serialize(u);
           System.out.println("存档成功");
       }
        //System.exit(0);
    }

    //判断谁赢了
    public int compare(String playerChoice, String computerChoice) {
        if ("剪刀".equals(playerChoice)) {
            if ("剪刀".equals(computerChoice)) {
                return 0;
            } else if ("石头".equals(computerChoice)) {
                return -1;
            } else {
                return 1;
            }
        } else if ("石头".equals(playerChoice)) {
            if ("剪刀".equals(computerChoice)) {
                return 1;
            } else if ("石头".equals(computerChoice)) {
                return 0;
            } else {
                return -1;
            }
        } else {
            if ("剪刀".equals(computerChoice)) {
                return -1;
            } else if ("石头".equals(computerChoice)) {
                return 1;
            } else {
                return 0;
            }
        }

    }

    //判断玩家是否选择的是【石头】【剪刀】【布】
    public boolean isOk(String choice) {
        if (!choice.equals("石头") && !choice.equals("剪刀") && !choice.equals("布")) {
            return false;
        }
        return true;
    }

    //序列化玩家对象
    public void Serialize(User user) throws IOException {
        FileOutputStream fos = new FileOutputStream(new File("D:/user/" + user.getUserName() + ".user"));
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(user);
    }

    //发序列化获取玩家对象
    public User deserialize(String name) throws IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream(new File("D:/user/" + name + ".user"));
        ObjectInputStream ois = new ObjectInputStream(fis);
        User o = (User) ois.readObject();
        return o;
    }

    //玩家是否存在
    public boolean isExist(String name) {
        File file = new File("D:/user/" + name + ".user");
        //System.out.println(file.getName());
        if (file.exists()) {
            return true;
        }
        return false;
    }

    //main
    public static void main(String[] args) throws IOException, ClassNotFoundException {
       new RockPaperAndScissorsGame().start();//启动游戏
    }
}