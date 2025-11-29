package SupermarketManagementSystem;

import java.util.Scanner;

/**
 * 超市管理系统主界面
 */
public class MainMenu {

    //模块枚举
    public enum ModuleChoices {
        CASHIERMODULE, PRODUCTMODULE, SYSTEMMODULE,EXIT
    }

    //系统主界面
    public static void mainMenu() throws Exception {
        Scanner sc = new Scanner(System.in);
        loop:
        while (true) {
            System.out.println("-------------超市管理系统-----------");
            System.out.println("1.收银模块");
            System.out.println("2.商品模块");
            System.out.println("3.系统管理模块");
            System.out.println("4.退出");
            System.out.println("-------------超市管理系统-----------");
            System.out.println("请输入你的选择：");
            String choice = sc.next();
            ModuleChoices moduleChoice = getModuleChoice(choice);
            switch (moduleChoice) {
                case CASHIERMODULE:
                    CashierModule.cashierLogin();
                    break;
                case PRODUCTMODULE:
                    ProductManagementModule.productManagement();
                    break;
                case SYSTEMMODULE:
                    SystemManagementModule.systemManagement();
                    break;
                default:
                    System.out.println("退出");
                    break loop;
            }
        }
    }

    //获得枚举
    public static ModuleChoices getModuleChoice(String choice) {
        if (choice.equals("1")) {
            return ModuleChoices.CASHIERMODULE;
        } else if (choice.equals("2")) {
            return ModuleChoices.PRODUCTMODULE;
        } else if (choice.equals("3")) {
            return ModuleChoices.SYSTEMMODULE;
        }
        return ModuleChoices.EXIT;
    }
}
