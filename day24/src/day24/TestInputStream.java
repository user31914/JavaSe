package day24;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class TestInputStream {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("D:/aaa/hello.txt");
//        int read = fis.read();
//        System.out.println(read);
        //GBK 2个字节   UTF-8 3个字节
        //字节流便于读取二进制文件
        //将InputStream转换为InputStreamReader
        InputStreamReader isr = new InputStreamReader(fis, "UTF-8");
        BufferedReader br = new BufferedReader(isr);
        String line ;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
            fis.close();
        }


    }
}
