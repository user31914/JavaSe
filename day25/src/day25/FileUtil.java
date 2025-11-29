package day25;

import java.util.Random;

public class FileUtil {
    public static void readFile() {
        int t= new Random().nextInt(2000);
        try {
            Thread.sleep(t);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("文件读取完成,耗时"+t+"毫秒");

    }
}
