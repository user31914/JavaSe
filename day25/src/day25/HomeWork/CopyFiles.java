package day25.HomeWork;

import java.io.*;
import java.text.DecimalFormat;

public class CopyFiles {
    public static void main(String[] args) throws IOException {
      Thread t1=new Thread(()->{
          try {
              copyFile("D:/aaa/hello.txt","D:/aaa/hello_1.docx");
          } catch (IOException e) {
              throw new RuntimeException(e);
          }
      });
        Thread t2=new Thread(()->{
            try {
                copyFile("D:/aaa/h.jpg","D:/aaa/h_h.jpg");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        t1.start();
        t2.start();
    }
    public static void copyFile(String srcPath, String destPath) throws IOException {
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(srcPath));
        BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destPath));
        DecimalFormat df=new DecimalFormat("#0.00%");//格式化十进制数字
        int len;
        byte[] buffer = new byte[1024];
        double sum=0;
        while((len=bis.read(buffer))!=-1){
            sum+=len;
            bos.write( buffer,0,len);
           double process=sum/new File(srcPath).length();
            System.out.println(new File(srcPath).getName()+"文件复制进度:"+df.format(process));
        }
        System.out.println(new File(srcPath).getName()+"复制完成");
    }
}
