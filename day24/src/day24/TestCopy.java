package day24;

import java.io.*;

public class TestCopy {
    public static void main(String[] args) throws IOException {
       // copyBuffer(new File("C:\\Users\\huanghua\\Desktop\\学习\\大话设计模式.pdf"),
        //        new File("D:/aaa/资料.pdf"));
    }
    public static void copy(File src, File dest) throws IOException {
        FileInputStream fis = new FileInputStream(src);
        FileOutputStream fos = new FileOutputStream(dest);
        int read;
        while((read=fis.read())!=-1){
             fos.write(read);
        }
        fis.close();
        fos.close();
    }
    public static void copyBuffer(File src, File dest) throws IOException {
        FileInputStream fis = new FileInputStream(src);
        FileOutputStream fos = new FileOutputStream(dest);
        BufferedInputStream bis = new BufferedInputStream(fis);
        BufferedOutputStream bos = new BufferedOutputStream(fos);
        int read;
        byte[] bytes = new byte[1024];
        while((read=bis.read(bytes))!=-1){
            bos.write(bytes,0,read);
        }
        bis.close();
        bos.close();
    }
}
