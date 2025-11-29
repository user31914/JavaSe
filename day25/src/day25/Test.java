package day25;

public class Test {
    public static void main(String[] args) {
        //lambda表达式
//        new Thread(){
//            public void run(){
//                FileUtil.readFile();
//            }
//        }.start();
         //方法引用
        new Thread(FileUtil::readFile).start();
        System.out.println("主程序运行");
    }
}
