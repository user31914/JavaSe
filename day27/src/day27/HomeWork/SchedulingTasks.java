package day27.HomeWork;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class SchedulingTasks {
    static int num=1;
    public static void main(String[] args) {
        //5.使用线程池完成三个调度任务：
        //任务1：2分钟后复制一个文本文件到d盘下
        //任务2：30秒后显示当前系统时间
        //任务3：1分种后读取新复制的文件打印到屏幕上，如果文件不存在，
        // 每隔30秒检测一次，直到读取到文件内容，打印完后，退出虚拟机
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(3);
        test1(scheduledExecutorService);
        test2(scheduledExecutorService);
        test3(scheduledExecutorService);


    }
    public static void test1(ScheduledExecutorService scheduledExecutorService){
        System.out.println("任务1: 2分钟后复制一个文本文件到d盘");
        scheduledExecutorService.schedule(() -> {
            System.out.println("任务1开始执行:");
            try {
                copyFile("C:\\Users\\huanghua\\Desktop\\作业测试文件.txt", "D:/文件复制.txt");
                System.out.println("文件复制完成");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }, 2, TimeUnit.MINUTES);
    }
    public static void test2(ScheduledExecutorService scheduledExecutorService){
        System.out.println("任务2: 30秒后显示当前系统时间");
        scheduledExecutorService.schedule(() -> {
            System.out.println("任务2开始执行:");
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String format = dtf.format(LocalDateTime.now());
            System.out.println("当前系统时间是:" + format);
        }, 30, TimeUnit.SECONDS);
    }
    public static void test3(ScheduledExecutorService scheduledExecutorService){
        System.out.println("任务3: 1分钟后打印复制文件，不存在则30秒后重新判断");
        scheduledExecutorService.scheduleAtFixedRate(
                () -> {
                    System.out.println("任务3开始执行:");
                    File file = new File("D:/文件复制.txt");
                    boolean exists = file.exists();
                    if(!exists){
                        System.out.println("第"+(num++)+"个30秒开始,文件不存在");
                    }
                    else {
                        try {
                            System.out.println("第"+(num++)+"个30秒开始,文件已经存在,开始打印内容");
                            TimeUnit.SECONDS.sleep(1);
                            FileInputStream fis = new FileInputStream(file);
                            BufferedReader br = new BufferedReader(new InputStreamReader(fis));
                            String line;
                            while ((line = br.readLine()) != null) {
                                System.out.println(line);
                            }
                            System.out.println("打印完成");
                            br.close();
                            System.exit(0);

                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                    }
                },
                60, 30, TimeUnit.SECONDS);
    }

    public static void copyFile(String src, String dest) throws IOException {
        FileInputStream fis = new FileInputStream(src);
        FileOutputStream fos = new FileOutputStream(dest);
        BufferedInputStream bis = new BufferedInputStream(fis);
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        byte[] buffer = new byte[1024];
        int length;
        while ((length = bis.read(buffer)) != -1) {
            bos.write(buffer, 0, length);
        }
        bis.close();
        bos.close();
    }
}
